package com.internship.jobportal.dto;

import jakarta.validation.constraints.Size;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TagDto implements Serializable {

    private Long id;

    @Size(max = 50, message = "Tag name must be at most 50 characters")
    private String name;
}
