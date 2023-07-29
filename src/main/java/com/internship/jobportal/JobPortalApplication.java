package com.internship.jobportal;

<<<<<<< HEAD
<<<<<<< HEAD
//import com.internship.jobportal.model.Account;
import com.internship.jobportal.model.User;
import com.internship.jobportal.model.auth.Permission;
import com.internship.jobportal.model.auth.Role;
import com.internship.jobportal.model.contanst.Gender;

import com.internship.jobportal.repository.auth.RoleRepository;
import com.internship.jobportal.repository.auth.RoleRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import java.util.List;
import java.util.Set;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Job Portal REST API Documentation",
                description = "API documentation for backend group 1",
                version = "v1.0"
        )
=======
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
=======
import com.google.firebase.database.annotations.NotNull;
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
<<<<<<< HEAD
@OpenAPIDefinition(
    info = @Info(
        title = "Job Portal REST API Documentation",
        description = "API documentation for backend group 1",
        version = "v1.0"
    )
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
)
=======
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
public class JobPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobPortalApplication.class, args);
    }

<<<<<<< HEAD
<<<<<<< HEAD
@Bean
CommandLineRunner runner(UserRepository repo, RoleRepository roleRepo) {
    return args -> {
        Permission permission1 = Permission.builder()
            .id(1L)
            .name("post")
            .build();

        Permission permission2 = Permission.builder()
            .id(2L)
            .name("intervew")
            .build();

        Role role = Role.builder()
            .id(1L)
            .name("Interviewer")
            .permissions(List.of(permission1, permission2))
            .build();

        roleRepo.save(role);

        Role savedRole = roleRepo.save(role);

        User user = new User();
        user.setId(1L);
        user.setUsername("hoangphi");
        user.setPassword("234");
        user.setGender(Gender.MALE);
        user.setPhoneNumber("0327876792");
        user.setEmail("phido76792@gmail.com");
        user.setFirstName("Hoang");
        user.setLastName("Phi");
        user.setActive(true);
        user.setRoles(Set.of(savedRole));
        user.setRole("Interviewer");
        repo.save(user);
    };
}
=======
>>>>>>> 5bddaf407533268bed19818ebdcf097cb61fff02
=======
    @Bean
    public WebMvcConfigurer corsConfigurer(){
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(@NotNull CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("*")
                        .allowedMethods("HEAD", "GET", "PUT", "POST", "DELETE", "PATCH");
            }
        };
    }
>>>>>>> 192277a0e67e0c7855a5dad644225a485a151bef
}

