package com.portal.jobportal.services;

import com.portal.jobportal.entity.*;
import com.portal.jobportal.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class JobPostActivityService {

    private final JobPostActivityRepository jobPostActivityRepository;
    private final JobSeekerApplyRepository jobSeekerApplyRepository;
    private final JobSeekerSaveRepository jobSeekerSaveRepository;

    @Autowired
    public JobPostActivityService(JobPostActivityRepository jobPostActivityRepository,
                                   JobSeekerApplyRepository jobSeekerApplyRepository,
                                   JobSeekerSaveRepository jobSeekerSaveRepository) {
        this.jobPostActivityRepository = jobPostActivityRepository;
        this.jobSeekerApplyRepository = jobSeekerApplyRepository;
        this.jobSeekerSaveRepository = jobSeekerSaveRepository;
    }

    public JobPostActivity addNew(JobPostActivity jobPostActivity) {
        jobPostActivity.setPostedDate(new Date());
        return jobPostActivityRepository.save(jobPostActivity);
    }

    public List<JobPostActivity> getAll() {
        return jobPostActivityRepository.findAllOrderByPostedDateDesc();
    }

    public Optional<JobPostActivity> getOne(int id) {
        return jobPostActivityRepository.findById(id);
    }

    public List<JobPostActivity> getByPostedBy(int userId) {
        return jobPostActivityRepository.findByPostedById(userId);
    }

    public List<JobPostActivity> search(String job, String location) {
        return jobPostActivityRepository.searchJobs(
                Objects.requireNonNullElse(job, ""),
                Objects.requireNonNullElse(location, ""));
    }

    public List<JobPostActivity> getAllWithCandidateCount() {
        List<JobPostActivity> jobs = jobPostActivityRepository.findAllOrderByPostedDateDesc();
        for (JobPostActivity job : jobs) {
            job.setTotalCandidates(jobSeekerApplyRepository.countByJobPostId(job.getJobPostId()));
        }
        return jobs;
    }

    public List<JobPostActivity> getJobsForSeeker(int seekerId) {
        List<JobPostActivity> jobs = jobPostActivityRepository.findAllOrderByPostedDateDesc();
        List<JobSeekerApply> applied = jobSeekerApplyRepository.findByUserId(seekerId);
        List<JobSeekerSave> saved = jobSeekerSaveRepository.findByUserId(seekerId);

        for (JobPostActivity job : jobs) {
            job.setIsActive(applied.stream().anyMatch(a -> a.getJob().getJobPostId() == job.getJobPostId()));
            job.setIsSaved(saved.stream().anyMatch(s -> s.getJob().getJobPostId() == job.getJobPostId()));
        }
        return jobs;
    }

    public void deleteJob(int id) {
        jobPostActivityRepository.deleteById(id);
    }
}
