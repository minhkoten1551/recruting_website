package com.internship.jobportal.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import java.util.Map;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public abstract class DtoUtil {
    private static final ObjectMapper objectMapper = new ObjectMapper();
    public static Map<String, Object> filterNullValue(Object src){
        var fieldMap = objectMapper.convertValue(src, new TypeReference<Map<String, Object>>(){});
        // Get rid of null fields
        return fieldMap.entrySet().stream().
                filter(entry -> entry.getValue() != null && StringUtils.isNotBlank(entry.getValue().toString()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
