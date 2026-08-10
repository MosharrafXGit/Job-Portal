package com.portal.jobportal.config;

import com.portal.jobportal.entity.UsersType;
import com.portal.jobportal.repository.UsersTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsersTypeRepository usersTypeRepository;

    @Autowired
    public DataInitializer(UsersTypeRepository usersTypeRepository) {
        this.usersTypeRepository = usersTypeRepository;
    }

    @Override
    public void run(String... args) {
        if (usersTypeRepository.count() == 0) {
            UsersType recruiter = new UsersType();
            recruiter.setUserTypeName("Recruiter");
            usersTypeRepository.save(recruiter);

            UsersType jobSeeker = new UsersType();
            jobSeeker.setUserTypeName("Job Seeker");
            usersTypeRepository.save(jobSeeker);

            System.out.println("✅ Default user types created: Recruiter, Job Seeker");
        }
    }
}
