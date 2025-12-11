package com.backend.university.controller;


import com.backend.university.entity.Department;
import com.backend.university.service.DepartmentService;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
@Slf4j
@AllArgsConstructor
public class DepartmentController {

    @Autowired
    private final DepartmentService departmentService;


@GetMapping
    public List<Department> getAll(){
    return departmentService.getAll();
}
@GetMapping("/{id}")
    public Department getById(@Positive @PathVariable("/id") Long id) {
    return departmentService.findById(id);
}
@PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Department create(@Validated @RequestBody Department department) {
    return departmentService.create(department);
}

@PutMapping("/{id}")
public Department replaceOrCreate(@Positive @PathVariable("id") Long id,
                       @Validated @RequestBody Department department){
    return departmentService.replaceOrCreate(id, department);
}
@PatchMapping("/{id}")
public Department update(@Positive @PathVariable("id") Long id,
                         @Validated @RequestBody Department department) {
    return departmentService.update(id, department);
}


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Positive @PathVariable("id") Long id) {
    departmentService.deleteById(id);
    }



}
