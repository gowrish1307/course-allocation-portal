package com.gowrish.courseallocation.controller;

import com.gowrish.courseallocation.entity.Course;
import com.gowrish.courseallocation.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public Course createCourse(
            @RequestBody Course course) {

        return courseService.createCourse(course);
    }

    @GetMapping
    public List<Course> getAllCourses() {

        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourseById(
            @PathVariable String id) {

        return courseService.getCourseById(id);
    }

    @PutMapping("/{id}")
    public Course updateCourse(
            @PathVariable String id,
            @RequestBody Course course) {

        return courseService.updateCourse(
                id,
                course);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(
            @PathVariable String id) {

        courseService.deleteCourse(id);
    }
}