package com.portal.jobportal.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "job_seeker_apply", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "job_post_id"})
})
public class JobSeekerApply implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private JobSeekerProfile userId;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "job_post_id")
    private JobPostActivity job;

    @Column(name = "cover_letter", columnDefinition = "TEXT")
    private String coverLetter;

    @DateTimeFormat(pattern = "dd-MM-yyyy")
    private Date applyDate;

    public JobSeekerApply() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public JobSeekerProfile getUserId() { return userId; }
    public void setUserId(JobSeekerProfile userId) { this.userId = userId; }

    public JobPostActivity getJob() { return job; }
    public void setJob(JobPostActivity job) { this.job = job; }

    public String getCoverLetter() { return coverLetter; }
    public void setCoverLetter(String coverLetter) { this.coverLetter = coverLetter; }

    public Date getApplyDate() { return applyDate; }
    public void setApplyDate(Date applyDate) { this.applyDate = applyDate; }
}
