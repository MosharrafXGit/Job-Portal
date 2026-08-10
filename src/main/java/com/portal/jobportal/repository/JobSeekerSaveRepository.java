package com.portal.jobportal.repository;

import com.portal.jobportal.entity.JobSeekerSave;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobSeekerSaveRepository extends JpaRepository<JobSeekerSave, Integer> {

    @Query("SELECT j FROM JobSeekerSave j WHERE j.userId.userAccountId = :userId")
    List<JobSeekerSave> findByUserId(@Param("userId") int userId);

    @Query("SELECT j FROM JobSeekerSave j WHERE j.userId.userAccountId = :userId AND j.job.jobPostId = :jobPostId")
    List<JobSeekerSave> findByUserIdAndJobPostId(@Param("userId") int userId, @Param("jobPostId") int jobPostId);
}
