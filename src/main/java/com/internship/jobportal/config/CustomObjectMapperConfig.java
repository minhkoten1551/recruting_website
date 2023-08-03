package com.internship.jobportal.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

//@Configuration
//public class CustomObjectMapperConfig {
//
//        @Bean
//        @Primary
//        public ObjectMapper objectMapper(Jackson2ObjectMapperBuilder builder) {
//            return builder.build()
//                    .withObjectMapper(new Jackson2ObjectMapperBuilder)
//        }
//    }
//}
