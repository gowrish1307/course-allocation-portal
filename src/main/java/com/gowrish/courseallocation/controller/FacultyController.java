package com.gowrish.courseallocation.controller;

import com.gowrish.courseallocation.entity.Faculty;
import com.gowrish.courseallocation.service.FacultyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/faculty")
@RequiredArgsConstructor
public class FacultyController {

    private final FacultyService facultyService;

    @PostMapping
    public Faculty createFaculty(
            @RequestBody Faculty faculty) {

        return facultyService.createFaculty(faculty);
    }

    @GetMapping
    public List<Faculty> getAllFaculty() {

        return facultyService.getAllFaculty();
    }

    @GetMapping("/{id}")
    public Faculty getFacultyById(
            @PathVariable String id) {

        return facultyService.getFacultyById(id);
    }

    @PutMapping("/{id}")
    public Faculty updateFaculty(
            @PathVariable String id,
            @RequestBody Faculty faculty) {

        return facultyService.updateFaculty(
                id,
                faculty);
    }

    @DeleteMapping("/{id}")
    public void deleteFaculty(
            @PathVariable String id) {

        facultyService.deleteFaculty(id);
    }
}