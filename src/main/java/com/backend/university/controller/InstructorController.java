package com.backend.university.controller;

import com.backend.university.entity.Instructor;
import com.backend.university.service.InstructorService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
@AllArgsConstructor
@Slf4j
public class InstructorController {

    private final InstructorService instructorService;

    @GetMapping
    public List<Instructor> getAll() {
        return instructorService.getAll();
    }

    @GetMapping("/{id}")
public Instructor getById(@Positive  @PathVariable("id") Long id) {
        return instructorService.findById(id);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Instructor create(@Validated @RequestBody @Valid Instructor instructor) {
        return instructorService.create(instructor);
    }
    @PutMapping("/{id}")
    public Instructor replaceOrCreate(@Positive @PathVariable("id") Long id,
                                      @Validated @RequestBody  Instructor instructor){
        return instructorService.replaceOrCreate(id, instructor);
    }
    @PatchMapping
    public Instructor update(@Positive @PathVariable("id") Long id,
                             @Validated @RequestBody Instructor instructor) {
        return instructorService.update(id, instructor);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Positive @PathVariable("id") Long id) {
        instructorService.deleteById(id);
    }


}


