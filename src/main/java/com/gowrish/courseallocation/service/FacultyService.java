package com.gowrish.courseallocation.service;

import com.gowrish.courseallocation.entity.Faculty;
import com.gowrish.courseallocation.exception.ResourceNotFoundException;
import com.gowrish.courseallocation.repository.FacultyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FacultyService {

    private final FacultyRepository facultyRepository;

    public Faculty createFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    public List<Faculty> getAllFaculty() {
        return facultyRepository.findAll();
    }

    public Faculty getFacultyById(String id) {
        return facultyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));
    }

    public Faculty updateFaculty(
            String id,
            Faculty updatedFaculty) {

        Faculty faculty = getFacultyById(id);

        faculty.setFacultyCode(updatedFaculty.getFacultyCode());
        faculty.setName(updatedFaculty.getName());
        faculty.setEmail(updatedFaculty.getEmail());
        faculty.setDepartment(updatedFaculty.getDepartment());

        return facultyRepository.save(faculty);
    }

    public void deleteFaculty(String id) {
        facultyRepository.deleteById(id);
    }
}