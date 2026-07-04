package com.gowrish.courseallocation.service;

import com.gowrish.courseallocation.entity.Course;
import com.gowrish.courseallocation.exception.ResourceNotFoundException;
import com.gowrish.courseallocation.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(String id) {
        return courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));
    }

    public Course updateCourse(
            String id,
            Course updatedCourse) {

        Course course = getCourseById(id);

        course.setCode(updatedCourse.getCode());
        course.setTitle(updatedCourse.getTitle());
        course.setCredits(updatedCourse.getCredits());
        course.setCapacity(updatedCourse.getCapacity());

        return courseRepository.save(course);
    }

    public void deleteCourse(String id) {
        courseRepository.deleteById(id);
    }
}