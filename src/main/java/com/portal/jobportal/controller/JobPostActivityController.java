package com.portal.jobportal.controller;

import com.portal.jobportal.entity.*;
import com.portal.jobportal.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.portal.jobportal.repository.UsersRepository;

import java.util.List;

@Controller
public class JobPostActivityController {

    private final UsersService usersService;
    private final JobPostActivityService jobPostActivityService;
    private final JobSeekerApplyService jobSeekerApplyService;
    private final JobSeekerSaveService jobSeekerSaveService;
    private final JobSeekerProfileService jobSeekerProfileService;
    private final UsersRepository usersRepository;

    @Autowired
    public JobPostActivityController(UsersService usersService,
                                      JobPostActivityService jobPostActivityService,
                                      JobSeekerApplyService jobSeekerApplyService,
                                      JobSeekerSaveService jobSeekerSaveService,
                                      JobSeekerProfileService jobSeekerProfileService,
                                      UsersRepository usersRepository) {
        this.usersService = usersService;
        this.jobPostActivityService = jobPostActivityService;
        this.jobSeekerApplyService = jobSeekerApplyService;
        this.jobSeekerSaveService = jobSeekerSaveService;
        this.jobSeekerProfileService = jobSeekerProfileService;
        this.usersRepository = usersRepository;
    }

    @GetMapping("/dashboard/")
    public String searchJobs(Model model) {
        Object currentUserProfile = usersService.getCurrentUserProfile();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (!(authentication instanceof AnonymousAuthenticationToken)) {
            String currentUsername = authentication.getName();
            model.addAttribute("username", currentUsername);

            Users user = usersRepository.findByEmail(currentUsername)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found"));

            if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("Recruiter"))) {
                List<JobPostActivity> jobs = jobPostActivityService.getByPostedBy(user.getUserId());
                for (JobPostActivity job : jobs) {
                    job.setTotalCandidates(jobSeekerApplyService.getCandidateCount(job.getJobPostId()));
                }
                model.addAttribute("jobPost", jobs);
            } else {
                List<JobPostActivity> jobs = jobPostActivityService.getJobsForSeeker(user.getUserId());
                model.addAttribute("jobPost", jobs);
            }
        }

        model.addAttribute("user", currentUserProfile);
        return "dashboard";
    }

    @GetMapping("/dashboard/add")
    public String addJob(Model model) {
        model.addAttribute("jobPostActivity", new JobPostActivity());
        model.addAttribute("user", usersService.getCurrentUserProfile());
        return "add-job";
    }

    @PostMapping("/dashboard/add")
    public String addJobPost(@ModelAttribute("jobPostActivity") JobPostActivity jobPostActivity,
                             @RequestParam("companyName") String companyName,
                             @RequestParam("city") String city,
                             @RequestParam("state") String state,
                             @RequestParam("country") String country,
                             Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Users user = usersRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        JobCompany company = new JobCompany(companyName);
        JobLocation location = new JobLocation(city, state, country);

        jobPostActivity.setJobCompanyId(company);
        jobPostActivity.setJobLocationId(location);
        jobPostActivity.setPostedById(user);

        jobPostActivityService.addNew(jobPostActivity);

        return "redirect:/dashboard/";
    }

    @GetMapping("/job-details-apply/{id}")
    public String jobDetailsApply(@PathVariable("id") int id, Model model) {
        JobPostActivity job = jobPostActivityService.getOne(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Users user = usersRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        boolean isSeeker = auth.getAuthorities().contains(new SimpleGrantedAuthority("Job Seeker"));
        boolean isApplied = false;
        boolean isSaved = false;

        if (isSeeker) {
            isApplied = jobSeekerApplyService.getApplicationsBySeeker(user.getUserId())
                    .stream().anyMatch(a -> a.getJob().getJobPostId() == id);
            isSaved = jobSeekerSaveService.isJobSaved(user.getUserId(), id);
        }

        List<JobSeekerApply> candidates = jobSeekerApplyService.getApplicationsForJob(id);

        model.addAttribute("job", job);
        model.addAttribute("isApplied", isApplied);
        model.addAttribute("isSaved", isSaved);
        model.addAttribute("candidates", candidates);
        model.addAttribute("user", usersService.getCurrentUserProfile());
        model.addAttribute("username", auth.getName());
        return "job-details";
    }

    @PostMapping("/job-details-apply/apply/{id}")
    public String applyForJob(@PathVariable("id") int id,
                              @RequestParam(value = "coverLetter", required = false) String coverLetter) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Users user = usersRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        JobSeekerProfile seeker = jobSeekerProfileService.getById(user.getUserId())
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        JobPostActivity job = jobPostActivityService.getOne(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        jobSeekerApplyService.applyForJob(seeker, job, coverLetter);

        return "redirect:/job-details-apply/" + id;
    }

    @PostMapping("/job-details-apply/save/{id}")
    public String saveJob(@PathVariable("id") int id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Users user = usersRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        JobSeekerProfile seeker = jobSeekerProfileService.getById(user.getUserId())
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        JobPostActivity job = jobPostActivityService.getOne(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        jobSeekerSaveService.saveJob(seeker, job);

        return "redirect:/job-details-apply/" + id;
    }

    @GetMapping("/saved-jobs/")
    public String savedJobs(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Users user = usersRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        List<JobSeekerSave> savedJobs = jobSeekerSaveService.getSavedJobsBySeeker(user.getUserId());
        model.addAttribute("savedJobs", savedJobs);
        model.addAttribute("user", usersService.getCurrentUserProfile());
        model.addAttribute("username", auth.getName());
        return "saved-jobs";
    }

    @GetMapping("/saved-jobs/remove/{id}")
    public String removeSavedJob(@PathVariable("id") int id) {
        jobSeekerSaveService.unsaveJob(id);
        return "redirect:/saved-jobs/";
    }

    @GetMapping("/global-search/")
    public String globalSearch(@RequestParam(value = "job", required = false) String job,
                               @RequestParam(value = "location", required = false) String location,
                               Model model) {
        List<JobPostActivity> jobs = jobPostActivityService.search(job, location);
        model.addAttribute("jobPost", jobs);
        model.addAttribute("job", job);
        model.addAttribute("location", location);
        return "global-search";
    }
}
