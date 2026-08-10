package com.portal.jobportal.entity;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "job_seeker_save", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "job_post_id"})
})
public class JobSeekerSave implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private JobSeekerProfile userId;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "job_post_id")
    private JobPostActivity job;

    public JobSeekerSave() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public JobSeekerProfile getUserId() { return userId; }
    public void setUserId(JobSeekerProfile userId) { this.userId = userId; }

    public JobPostActivity getJob() { return job; }
    public void setJob(JobPostActivity job) { this.job = job; }
}
