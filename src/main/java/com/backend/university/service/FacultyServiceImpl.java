package com.backend.university.service;

import com.backend.university.entity.Faculty;

import com.backend.university.exceptions.FacultyNotFoundException;
import com.backend.university.repository.FacultyRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class FacultyServiceImpl implements FacultyService {
    @Autowired
    private final FacultyRepository facultyRepository;

    @Override
    public List<Faculty> getAll() {
        return facultyRepository.findAll();
    }

    @Override
    public Faculty findById(Long id) {
        return facultyRepository
                .findById(id)
                .orElseThrow(() -> new FacultyNotFoundException(id + "'li kurs bulunamadı."));
    }
    @Override
    public Faculty create(Faculty faculty){
        return facultyRepository.save(faculty);
    }

    @Override
    public Faculty replaceOrCreate(Long id, Faculty faculty) {
       Optional<Faculty> facultyOptional = facultyRepository.findById(id);
       if (facultyOptional.isPresent()) {
           faculty.setId(id);

       }
       return facultyRepository.save(faculty);
    }

    @Override
    public Faculty update(Long id, Faculty faculty) {
        Faculty facultyToUpdate = facultyRepository
                .findById(id)
                .orElseThrow( () -> new FacultyNotFoundException(id + "'li kurs bulunamadı."));
        if (faculty.getName() != null) {
        facultyToUpdate.setName(faculty.getName());}
       return facultyRepository.save(facultyToUpdate);



    }

    @Override
    public void delete(Long id) {
          facultyRepository.deleteById(id);
    }

    @Override
    public List<Faculty> searchFacultyByName(String name) {
        return facultyRepository.searchFacultyByName(name);
    }
    @Override
    public List<Faculty> searchFacultyByNameOrEmail(String search) {
        return facultyRepository.searchFacultyByNameOrEmail(search);
    }
}
