package com.backend.university.repository;

import com.backend.university.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    @Query("SELECT f FROM Faculty f WHERE f.name LIKE %:name%")
    List<Faculty> searchFacultyByName(@Param("name") String facultyName);

    @Query("SELECT f FROM Faculty f WHERE f.name LIKE CONCAT('%', :search, '%') OR f.email LIKE CONCAT('%', :search, '%')")
    List<Faculty> searchFacultyByNameOrEmail(@Param("search") String name);
}
