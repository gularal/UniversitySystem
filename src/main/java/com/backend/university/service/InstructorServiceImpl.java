package com.backend.university.service;


import com.backend.university.entity.Instructor;

import com.backend.university.exceptions.InstructorNotFoundException;
import com.backend.university.repository.InstructorRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class InstructorServiceImpl implements InstructorService {
    @Autowired
    private final InstructorRepository instructorRepository;



    @Override
    public List<Instructor> getAll() {
        return instructorRepository.findAll();
    }

    @Override
    public Instructor findById(Long id) {
        return instructorRepository
                .findById(id)
                .orElseThrow(() -> new InstructorNotFoundException(id + "'li kurs bulunamadı."));
    }

    @Override
    public Instructor create(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    @Override
    public Instructor replaceOrCreate(Long id, Instructor instructor) {
        Optional<Instructor> instructorOptional = instructorRepository.findById(id);
        if (instructorOptional.isPresent()) {
            instructor.setId(id);

            return instructorRepository.save(instructor);
        }
            return instructorRepository.save(instructor);

        }

        @Override
        public Instructor update (Long id, Instructor instructor){
            Instructor instructorToUpdate = instructorRepository
                    .findById(id)
                    .orElseThrow(() -> new InstructorNotFoundException(id + "'li kurs bulunamadı."));

            if (instructor.getFirstName() != null) {
                instructorToUpdate.setFirstName(instructor.getFirstName());
            }
            return instructorRepository.save(instructorToUpdate);
        }

            @Override
            public void deleteById (Long id){
                instructorRepository.deleteById(id);
            }
        }
