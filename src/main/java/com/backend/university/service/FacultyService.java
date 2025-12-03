package com.backend.university.service;

import com.backend.university.entity.Faculty;


import java.util.List;

public interface FacultyService {
    List<Faculty> getAll();
    Faculty findById(Long id);
    Faculty create(Faculty faculty);
    Faculty replaceOrCreate(Long id,Faculty faculty);
    Faculty update(Long id,Faculty faculty);
    void delete(Long id);
    List<Faculty> searchFacultyByName(String name);
    List<Faculty> searchFacultyByNameOrEmail(String search);

}

