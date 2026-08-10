package com.portal.jobportal.controller;

import com.portal.jobportal.entity.RecruiterProfile;
import com.portal.jobportal.services.RecruiterProfileService;
import com.portal.jobportal.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@RequestMapping("/recruiter-profile")
public class RecruiterProfileController {

    private final RecruiterProfileService recruiterProfileService;
    private final UsersService usersService;

    @Autowired
    public RecruiterProfileController(RecruiterProfileService recruiterProfileService,
                                       UsersService usersService) {
        this.recruiterProfileService = recruiterProfileService;
        this.usersService = usersService;
    }

    @GetMapping("/")
    public String recruiterProfile(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        RecruiterProfile profile = recruiterProfileService.getCurrentProfile();
        model.addAttribute("profile", profile);
        model.addAttribute("user", profile);
        model.addAttribute("username", auth.getName());
        return "recruiter-profile";
    }

    @PostMapping("/update")
    public String updateProfile(@RequestParam("firstName") String firstName,
                                @RequestParam("lastName") String lastName,
                                @RequestParam("city") String city,
                                @RequestParam("state") String state,
                                @RequestParam("country") String country,
                                @RequestParam("company") String company,
                                @RequestParam(value = "photo", required = false) MultipartFile photo,
                                Model model) throws IOException {
        RecruiterProfile profile = recruiterProfileService.getCurrentProfile();
        profile.setFirstName(firstName);
        profile.setLastName(lastName);
        profile.setCity(city);
        profile.setState(state);
        profile.setCountry(country);
        profile.setCompany(company);

        if (photo != null && !photo.isEmpty()) {
            String photoPath = recruiterProfileService.savePhoto(photo);
            profile.setProfilePhoto(photoPath);
        }

        recruiterProfileService.save(profile);
        return "redirect:/recruiter-profile/";
    }
}
