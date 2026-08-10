package com.portal.jobportal.controller;

import com.portal.jobportal.entity.JobSeekerProfile;
import com.portal.jobportal.entity.Skills;
import com.portal.jobportal.services.JobSeekerProfileService;
import com.portal.jobportal.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/job-seeker-profile")
public class JobSeekerProfileController {

    private final JobSeekerProfileService jobSeekerProfileService;
    private final UsersService usersService;

    @Autowired
    public JobSeekerProfileController(JobSeekerProfileService jobSeekerProfileService,
                                       UsersService usersService) {
        this.jobSeekerProfileService = jobSeekerProfileService;
        this.usersService = usersService;
    }

    @GetMapping("/")
    public String seekerProfile(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        JobSeekerProfile profile = jobSeekerProfileService.getCurrentProfile();
        model.addAttribute("profile", profile);
        model.addAttribute("user", profile);
        model.addAttribute("username", auth.getName());
        return "job-seeker-profile";
    }

    @PostMapping("/update")
    public String updateProfile(@RequestParam("firstName") String firstName,
                                @RequestParam("lastName") String lastName,
                                @RequestParam("city") String city,
                                @RequestParam("state") String state,
                                @RequestParam("country") String country,
                                @RequestParam(value = "workAuthorization", required = false) String workAuthorization,
                                @RequestParam(value = "employmentType", required = false) String employmentType,
                                @RequestParam(value = "photo", required = false) MultipartFile photo,
                                @RequestParam(value = "resumeFile", required = false) MultipartFile resumeFile,
                                @RequestParam(value = "skillName", required = false) List<String> skillNames,
                                @RequestParam(value = "skillLevel", required = false) List<String> skillLevels,
                                @RequestParam(value = "skillYears", required = false) List<String> skillYears,
                                Model model) throws IOException {

        JobSeekerProfile profile = jobSeekerProfileService.getCurrentProfile();
        profile.setFirstName(firstName);
        profile.setLastName(lastName);
        profile.setCity(city);
        profile.setState(state);
        profile.setCountry(country);
        profile.setWorkAuthorization(workAuthorization);
        profile.setEmploymentType(employmentType);

        if (photo != null && !photo.isEmpty()) {
            String photoPath = jobSeekerProfileService.saveFile(photo, "photos");
            profile.setProfilePhoto(photoPath);
        }

        if (resumeFile != null && !resumeFile.isEmpty()) {
            String resumePath = jobSeekerProfileService.saveFile(resumeFile, "resumes");
            profile.setResume(resumePath);
        }

        // Handle skills
        if (skillNames != null && !skillNames.isEmpty()) {
            List<Skills> skills = new ArrayList<>();
            for (int i = 0; i < skillNames.size(); i++) {
                if (!skillNames.get(i).isBlank()) {
                    Skills skill = new Skills();
                    skill.setName(skillNames.get(i));
                    skill.setExperienceLevel(skillLevels != null && i < skillLevels.size() ? skillLevels.get(i) : "");
                    skill.setYearsOfExperience(skillYears != null && i < skillYears.size() ? skillYears.get(i) : "");
                    skill.setJobSeekerProfile(profile);
                    skills.add(skill);
                }
            }
            profile.setSkills(skills);
        }

        jobSeekerProfileService.save(profile);
        return "redirect:/job-seeker-profile/";
    }
}
