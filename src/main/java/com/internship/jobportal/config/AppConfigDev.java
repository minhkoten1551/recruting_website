package com.internship.jobportal.config;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.stereotype.Component;
/**
 * AppConfig for development profile
 *
 * This configuration class will run in Production profile,
 * which in turns enable Spring security for development purpose
 * @author Le Thanh
 */
@AllArgsConstructor
@Component
@Profile("developement")
public class AppConfigDev {
    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> web.ignoring()
                .requestMatchers("/**");
    }
}
