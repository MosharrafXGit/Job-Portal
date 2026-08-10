package com.portal.jobportal.services;

import com.portal.jobportal.entity.JobPostActivity;
import com.portal.jobportal.entity.JobSeekerApply;
import com.portal.jobportal.entity.JobSeekerProfile;
import com.portal.jobportal.repository.JobSeekerApplyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class JobSeekerApplyService {

    private final JobSeekerApplyRepository jobSeekerApplyRepository;

    @Autowired
    public JobSeekerApplyService(JobSeekerApplyRepository jobSeekerApplyRepository) {
        this.jobSeekerApplyRepository = jobSeekerApplyRepository;
    }

    public void applyForJob(JobSeekerProfile seeker, JobPostActivity job, String coverLetter) {
        JobSeekerApply apply = new JobSeekerApply();
        apply.setUserId(seeker);
        apply.setJob(job);
        apply.setCoverLetter(coverLetter);
        apply.setApplyDate(new Date());
        jobSeekerApplyRepository.save(apply);
    }

    public List<JobSeekerApply> getApplicationsBySeeker(int userId) {
        return jobSeekerApplyRepository.findByUserId(userId);
    }

    public List<JobSeekerApply> getApplicationsForJob(int jobPostId) {
        return jobSeekerApplyRepository.findByJobPostId(jobPostId);
    }

    public int getCandidateCount(int jobPostId) {
        return jobSeekerApplyRepository.countByJobPostId(jobPostId);
    }
}
