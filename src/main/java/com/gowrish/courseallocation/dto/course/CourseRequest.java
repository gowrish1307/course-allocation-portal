package com.gowrish.courseallocation.dto.course;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CourseRequest {

    @NotBlank
    private String code;

    @NotBlank
    private String title;

    @NotNull
    @Min(1)
    private Integer credits;

    @NotNull
    @Min(1)
    private Integer capacity;
}