package com.internship.jobportal.config;

import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.datatype.hibernate5.jakarta.Hibernate5JakartaModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JsonConfiguration {

    /**
     * This bean is needed to serialize and deserialize Hibernate entity.
     * Add this dependency to pom.xml
     *     <dependency>
     *       <groupId>com.fasterxml.jackson.datatype</groupId>
     *       <artifactId>jackson-datatype-hibernate5-jakarta</artifactId>
     *     </dependency>
     */

    @Bean
    public Module hibernateModule() {
        return new Hibernate5JakartaModule();
    }

}
