package com.internship.jobportal.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true) // singleton
@Component
public class DtoUtil {
    private Jackson2ObjectMapperBuilder jsonBuilder;
    private ObjectMapper objectMapper;

    @Autowired
    public DtoUtil(Jackson2ObjectMapperBuilder jsonBuilder) {
        this.jsonBuilder = jsonBuilder;
        this.objectMapper = jsonBuilder.build();
    }
    public Map<String, Object> filterNullValue(Object src){
        var fieldMap = this.objectMapper.convertValue(src, new TypeReference<Map<String, Object>>(){});
        // Get rid of null fields
        return fieldMap.entrySet().stream().
                filter(entry -> entry.getValue() != null && StringUtils.isNotBlank(entry.getValue().toString()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
