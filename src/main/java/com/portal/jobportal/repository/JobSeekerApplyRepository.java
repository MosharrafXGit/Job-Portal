package com.portal.jobportal.repository;

import com.portal.jobportal.entity.JobSeekerApply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobSeekerApplyRepository extends JpaRepository<JobSeekerApply, Integer> {

    @Query("SELECT j FROM JobSeekerApply j WHERE j.userId.userAccountId = :userId")
    List<JobSeekerApply> findByUserId(@Param("userId") int userId);

    @Query("SELECT j FROM JobSeekerApply j WHERE j.job.jobPostId = :jobPostId")
    List<JobSeekerApply> findByJobPostId(@Param("jobPostId") int jobPostId);

    @Query("SELECT COUNT(j) FROM JobSeekerApply j WHERE j.job.jobPostId = :jobPostId")
    int countByJobPostId(@Param("jobPostId") int jobPostId);
}
