package com.gowrish.courseallocation.dto.course;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CourseResponse {

    private String id;

    private String code;

    private String title;

    private Integer credits;

    private Integer capacity;
}