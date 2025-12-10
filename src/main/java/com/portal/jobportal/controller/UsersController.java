package com.portal.jobportal.controller;

import java.util.List;
import java.util.Optional;

import org.hibernate.usertype.UserType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.portal.jobportal.entity.Users;
import com.portal.jobportal.entity.UsersType;
import com.portal.jobportal.services.UsersService;
import com.portal.jobportal.services.UsersTypeServie;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;



@Controller
public class UsersController {
	
	private final UsersTypeServie usersTypeServie;
	
	private final UsersService usersService;
	
	public UsersController(UsersTypeServie usersTypeServie, UsersService usersService)
	{
		this.usersTypeServie=usersTypeServie;
		this.usersService=usersService;
	}
	
	@GetMapping("/register")
	public String register(Model model)
	{
		
		List<UsersType> usersTypes = usersTypeServie.getAll();
		model.addAttribute("getAllTypes",usersTypes);
		model.addAttribute(usersTypes);
		model.addAttribute("user",new Users());
		return "register";
		
	}
	
	@PostMapping("/register/new")
	public String userRegistration(@Valid Users users, Model model)
	{
//		Optional<Users> optionalUsers = usersService.getUserByEmail(users.getEmail());
//		
//		if(optionalUsers.isPresent())
//		{
//			model.addAttribute("error", "Email already exists");
//			List<UsersType> usersTypes = usersTypeServie.getAll();
//			model.addAttribute("getAllTypes",usersTypes);
//			model.addAttribute(usersTypes);
//			model.addAttribute("user",new Users());
//			return "register";
//			
//		}
//		
//		usersService.addNew(users);
//		return "dashboard";
		
		usersService.addNew(users);
		return "dashboard";
	}
	
	@GetMapping("/login")
	public String login()
	{
		return "login";
	}
	
	@GetMapping("/logout")
	public String logout(HttpServletRequest request, HttpServletResponse response)
	{
		Authentication authentication = SecurityContextHolder.getContext()
														.getAuthentication();
		if(authentication!=null)
		{
			new SecurityContextLogoutHandler().logout(request, response, authentication);
		}
		return "redirect:/";
	}

}
