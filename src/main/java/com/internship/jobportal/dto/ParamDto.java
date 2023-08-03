package com.internship.jobportal.dto;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;
@Getter
@Setter
@NoArgsConstructor
public class ParamDto {
    Map<String, Object> params = new HashMap<>();
    @JsonAnySetter
    public void setParam(String key, Object value){
        params.put(key, value);
    }
}
