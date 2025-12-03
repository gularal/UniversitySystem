package com.backend.university.service;


import com.backend.university.entity.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> getAll();
    Department findById(Long id);
    Department  create(Department department);
    Department replaceOrCreate(Long id,Department department); //replace
    Department update(Long id,Department department); // field update

    void deleteById(Long id);

}
