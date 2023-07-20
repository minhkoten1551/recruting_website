package com.internship.jobportal;

import com.internship.jobportal.dto.UserDto;
import com.internship.jobportal.model.Tag;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.candidate.Resume;
import com.internship.jobportal.model.contanst.Gender;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.model.post.OfficeLocation;
import com.internship.jobportal.repository.ApplicationRepository;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.repository.OfficeLocationRepository;
import com.internship.jobportal.repository.ResumeRepository;
import com.internship.jobportal.repository.TagRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "Job Portal REST API Documentation",
        description = "API documentation for backend group 1",
        version = "v1.0"
    )
)
public class JobPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobPortalApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(ResumeRepository resumeRepository,
        JobPostRepository jobPostRepository,
        ApplicationRepository applicationRepository,
        OfficeLocationRepository officeLocationRepository,
        UserRepository userRepository,
        TagRepository tagRepository) {
        return args -> {

            User user1 = new User();
            user1.setUsername("johndoe");
            user1.setPassword("123");
            user1.setGender(Gender.MALE);
            user1.setEmail("johndoe@example.com");
            user1.setFirstName("John");
            user1.setLastName("Doe");
            userRepository.save(user1);

            User user2 = new User();
            user2.setUsername("taylorswift");
            user2.setPassword("234");
            user2.setGender(Gender.FEMALE);
            user2.setEmail("tswift@example.com");
            user2.setFirstName("Taylor");
            user2.setLastName("Swift");
            userRepository.save(user2);

            Resume resume1 = new Resume(1L,
                "profile.jpg",
                "https://example.com/profile.jpg",
                1L,
                "jpg",
                LocalDate.now()
            );
            resumeRepository.save(resume1);

            Resume resume2 = new Resume(2L,
                "TSwift.jpg",
                "https://tswift.com/profile.jpg",
                2L,
                "jpg",
                LocalDate.now()
            );
            resumeRepository.save(resume2);

            OfficeLocation officeLocation1 = new OfficeLocation();
            officeLocation1.setCity("Las Vegas");
            officeLocation1.setStreet("Main Street");
            officeLocationRepository.save(officeLocation1);

            //List<Tag> tags = new ArrayList<>();
            Tag tag1 = new Tag();
            tag1.setName("Job");
            tagRepository.save(tag1);


            JobPost jobPost1 = new JobPost();
            jobPost1.setJobTitle("Software Engineer");
            jobPost1.setJobDescription("We are looking for a talented software engineer to join our team.");
            jobPost1.setOfficeLocation(officeLocation1);
            jobPost1.setStartDate(LocalDate.now());
            jobPost1.setEndDate(LocalDate.now().plusDays(30));
            jobPost1.setExpectedSalary(100000);
            jobPost1.setApplicationLimit(50);
            jobPost1.setEmploymentType("Full-time");
            jobPost1.setPostedBy(user1);
            jobPost1.getTags().add(tag1);
            //jobPost1.getTags().add(new Tag());
            jobPostRepository.save(jobPost1);

            Application application1 = new Application();
            application1.setId(1L); application1.setJobPost(jobPost1);
            application1.setResume(resume1);
            applicationRepository.save(application1);
        };
    }
}

