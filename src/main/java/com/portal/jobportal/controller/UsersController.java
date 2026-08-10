package com.portal.jobportal.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.portal.jobportal.entity.Users;
import com.portal.jobportal.entity.UsersType;
import com.portal.jobportal.services.EmailService;
import com.portal.jobportal.services.OtpService;
import com.portal.jobportal.services.UsersService;
import com.portal.jobportal.services.UsersTypeServie;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class UsersController {

    private final UsersTypeServie usersTypeServie;
    private final UsersService usersService;
    private final OtpService otpService;
    private final EmailService emailService;

    public UsersController(UsersTypeServie usersTypeServie, UsersService usersService,
                           OtpService otpService, EmailService emailService) {
        this.usersTypeServie = usersTypeServie;
        this.usersService = usersService;
        this.otpService = otpService;
        this.emailService = emailService;
    }

    @GetMapping("/register")
    public String register(Model model) {
        List<UsersType> usersTypes = usersTypeServie.getAll();
        model.addAttribute("getAllTypes", usersTypes);
        model.addAttribute("user", new Users());
        return "register";
    }

    @PostMapping("/register/new")
    public String userRegistration(@Valid Users users, Model model, HttpSession session) {
        // Check for duplicate email
        Optional<Users> optionalUsers = usersService.getUserByEmail(users.getEmail());
        if (optionalUsers.isPresent()) {
            model.addAttribute("error", "Email already registered. Please use a different email.");
            List<UsersType> usersTypes = usersTypeServie.getAll();
            model.addAttribute("getAllTypes", usersTypes);
            model.addAttribute("user", new Users());
            return "register";
        }

        // Store user data in session temporarily
        session.setAttribute("pendingUser", users);

        // Generate and send OTP
        String otp = otpService.generateOtp(users.getEmail());
        try {
            emailService.sendOtpEmail(users.getEmail(), otp);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to send OTP email. Please try again.");
            List<UsersType> usersTypes = usersTypeServie.getAll();
            model.addAttribute("getAllTypes", usersTypes);
            model.addAttribute("user", new Users());
            return "register";
        }

        model.addAttribute("email", users.getEmail());
        return "verify-otp";
    }

    @PostMapping("/register/verify-otp")
    public String verifyOtp(@RequestParam("otp") String otp, HttpSession session, Model model) {
        Users pendingUser = (Users) session.getAttribute("pendingUser");

        if (pendingUser == null) {
            return "redirect:/register";
        }

        if (otpService.validateOtp(pendingUser.getEmail(), otp)) {
            // OTP valid — save the user
            usersService.addNew(pendingUser);
            session.removeAttribute("pendingUser");
            return "redirect:/login?registered";
        } else {
            // OTP invalid or expired
            model.addAttribute("error", "Invalid or expired OTP. Please try again.");
            model.addAttribute("email", pendingUser.getEmail());
            return "verify-otp";
        }
    }

    @PostMapping("/register/resend-otp")
    public String resendOtp(HttpSession session, Model model) {
        Users pendingUser = (Users) session.getAttribute("pendingUser");

        if (pendingUser == null) {
            return "redirect:/register";
        }

        String otp = otpService.generateOtp(pendingUser.getEmail());
        try {
            emailService.sendOtpEmail(pendingUser.getEmail(), otp);
            model.addAttribute("success", "A new OTP has been sent to your email.");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to resend OTP. Please try again.");
        }

        model.addAttribute("email", pendingUser.getEmail());
        return "verify-otp";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            new SecurityContextLogoutHandler().logout(request, response, authentication);
        }
        return "redirect:/";
    }
}
