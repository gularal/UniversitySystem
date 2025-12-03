package com.backend.university.service;

import com.backend.university.entity.Instructor;

import java.util.List;

public interface InstructorService {
    List<Instructor> getAll();
    Instructor findById(Long id);
    Instructor  create(Instructor instructor);
    Instructor replaceOrCreate(Long id,Instructor instructor); //replace
    Instructor update(Long id,Instructor instructor); // field update

    void deleteById(Long id);
}
