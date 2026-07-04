package com.gowrish.courseallocation.repository;

import com.gowrish.courseallocation.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacultyRepository
        extends JpaRepository<Faculty, String> {
}