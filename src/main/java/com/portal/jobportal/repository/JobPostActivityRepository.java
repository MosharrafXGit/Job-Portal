package com.portal.jobportal.repository;

import com.portal.jobportal.entity.JobPostActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobPostActivityRepository extends JpaRepository<JobPostActivity, Integer> {

    @Query("SELECT j FROM JobPostActivity j WHERE j.postedById.userId = :userId ORDER BY j.postedDate DESC")
    List<JobPostActivity> findByPostedById(@Param("userId") int userId);

    @Query("SELECT j FROM JobPostActivity j WHERE " +
           "LOWER(j.jobTitle) LIKE LOWER(CONCAT('%', :job, '%')) OR " +
           "LOWER(j.jobLocationId.city) LIKE LOWER(CONCAT('%', :location, '%')) OR " +
           "LOWER(j.jobLocationId.state) LIKE LOWER(CONCAT('%', :location, '%')) OR " +
           "LOWER(j.jobCompanyId.name) LIKE LOWER(CONCAT('%', :job, '%'))")
    List<JobPostActivity> searchJobs(@Param("job") String job, @Param("location") String location);

    @Query("SELECT j FROM JobPostActivity j ORDER BY j.postedDate DESC")
    List<JobPostActivity> findAllOrderByPostedDateDesc();
}
