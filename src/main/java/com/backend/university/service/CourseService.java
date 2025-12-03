package com.backend.university.service;

import com.backend.university.entity.Course;

import java.util.List;

public interface CourseService {
    List<Course> getAll();
    Course findById(Long id);
    Course  create(Course course);
    Course replaceOrCreate(Long id,Course course); //replace
    Course update(Long id,Course course); // field update

    void deleteById(Long id);


}
