package com.portal.jobportal.services;

import com.portal.jobportal.entity.JobPostActivity;
import com.portal.jobportal.entity.JobSeekerProfile;
import com.portal.jobportal.entity.JobSeekerSave;
import com.portal.jobportal.repository.JobSeekerSaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobSeekerSaveService {

    private final JobSeekerSaveRepository jobSeekerSaveRepository;

    @Autowired
    public JobSeekerSaveService(JobSeekerSaveRepository jobSeekerSaveRepository) {
        this.jobSeekerSaveRepository = jobSeekerSaveRepository;
    }

    public void saveJob(JobSeekerProfile seeker, JobPostActivity job) {
        List<JobSeekerSave> existing = jobSeekerSaveRepository
                .findByUserIdAndJobPostId(seeker.getUserAccountId(), job.getJobPostId());
        if (existing.isEmpty()) {
            JobSeekerSave save = new JobSeekerSave();
            save.setUserId(seeker);
            save.setJob(job);
            jobSeekerSaveRepository.save(save);
        }
    }

    public void unsaveJob(int saveId) {
        jobSeekerSaveRepository.deleteById(saveId);
    }

    public List<JobSeekerSave> getSavedJobsBySeeker(int userId) {
        return jobSeekerSaveRepository.findByUserId(userId);
    }

    public boolean isJobSaved(int userId, int jobPostId) {
        return !jobSeekerSaveRepository.findByUserIdAndJobPostId(userId, jobPostId).isEmpty();
    }
}
