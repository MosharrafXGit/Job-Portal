package com.portal.jobportal.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Table(name = "job_post_activity")
public class JobPostActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_post_id")
    private int jobPostId;

    @ManyToOne
    @JoinColumn(name = "posted_by_id")
    private Users postedById;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "job_location_id")
    private JobLocation jobLocationId;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "job_company_id")
    private JobCompany jobCompanyId;

    @Column(name = "job_title")
    private String jobTitle;

    @Column(name = "description_of_job", columnDefinition = "TEXT")
    private String descriptionOfJob;

    private String jobType;
    private String salary;
    private String remote;
    private String experienceLevel;

    @DateTimeFormat(pattern = "dd-MM-yyyy")
    private Date postedDate;

    @Transient
    private int totalCandidates;

    @Transient
    private boolean isActive;

    @Transient
    private boolean isSaved;

    public JobPostActivity() {}

    public int getJobPostId() { return jobPostId; }
    public void setJobPostId(int jobPostId) { this.jobPostId = jobPostId; }

    public Users getPostedById() { return postedById; }
    public void setPostedById(Users postedById) { this.postedById = postedById; }

    public JobLocation getJobLocationId() { return jobLocationId; }
    public void setJobLocationId(JobLocation jobLocationId) { this.jobLocationId = jobLocationId; }

    public JobCompany getJobCompanyId() { return jobCompanyId; }
    public void setJobCompanyId(JobCompany jobCompanyId) { this.jobCompanyId = jobCompanyId; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getDescriptionOfJob() { return descriptionOfJob; }
    public void setDescriptionOfJob(String descriptionOfJob) { this.descriptionOfJob = descriptionOfJob; }

    public String getJobType() { return jobType; }
    public void setJobType(String jobType) { this.jobType = jobType; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public String getRemote() { return remote; }
    public void setRemote(String remote) { this.remote = remote; }

    public String getExperienceLevel() { return experienceLevel; }
    public void setExperienceLevel(String experienceLevel) { this.experienceLevel = experienceLevel; }

    public Date getPostedDate() { return postedDate; }
    public void setPostedDate(Date postedDate) { this.postedDate = postedDate; }

    public int getTotalCandidates() { return totalCandidates; }
    public void setTotalCandidates(int totalCandidates) { this.totalCandidates = totalCandidates; }

    public boolean getIsActive() { return isActive; }
    public void setIsActive(boolean active) { isActive = active; }

    public boolean getIsSaved() { return isSaved; }
    public void setIsSaved(boolean saved) { isSaved = saved; }
}
