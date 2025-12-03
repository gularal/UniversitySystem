package com.backend.university.service;

import com.backend.university.entity.Department;
import com.backend.university.exceptions.DepartmentNotFoundException;
import com.backend.university.repository.DepartmentRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    private final DepartmentRepository departmentRepository;

    @Override
    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    @Override
    public Department findById(Long id) {
        return departmentRepository
                .findById(id)
                .orElseThrow(() ->new DepartmentNotFoundException(id + "li depeartman bulunamadı."));
    }

    @Override
    public Department create(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public Department replaceOrCreate(Long id, Department department) {
        //PUT Requeat
        Optional<Department> optionalDepartment = departmentRepository.findById(id);
        if(optionalDepartment.isPresent()) {
            department.setId(id);
            return departmentRepository.save(department);
        }
        //yoksa
        return departmentRepository.save(department);
    }

    @Override
    public Department update(Long id, Department department) {
        //PATCH Request
        Department departmentToUpdate = departmentRepository
                .findById(id)
                .orElseThrow(() ->new DepartmentNotFoundException(id + "li depeartman bulunamadı."));
        if(department.getName() != null)
            departmentToUpdate.setName(department.getName());
        return departmentRepository.save(departmentToUpdate);
    }



    @Override
    public void deleteById(Long id) {
        departmentRepository.deleteById(id);

    }
}
