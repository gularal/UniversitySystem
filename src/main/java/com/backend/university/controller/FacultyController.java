package com.backend.university.controller;

import com.backend.university.entity.Faculty;
import com.backend.university.repository.FacultyRepository;
import com.backend.university.service.FacultyService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@Slf4j
@AllArgsConstructor // final kullandığımız için...
public class FacultyController {

    @Autowired
    private final FacultyService facultyService;

    @GetMapping("/search")
    public List<Faculty> searchByName(@Size(min=3) @NotEmpty @RequestParam("name") String name) {
        return facultyService.searchFacultyByName(name);
    }


    @GetMapping
    public List<Faculty> getAll(){
        return facultyService.getAll();
    }
    @GetMapping("/{id}")
    public Faculty getById(@Positive @PathVariable("id") Long id) {
        return facultyService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Faculty create(@Validated @RequestBody Faculty faculty) {
        return facultyService.create(faculty);
    }
    @PutMapping("/{id}")
    public Faculty replaceOrCreate(@Positive @PathVariable("id") Long id,
            @Validated @RequestBody Faculty faculty){
        return facultyService.replaceOrCreate(id, faculty);

    }

    @PatchMapping("/{id}")
    public Faculty update(@Positive @PathVariable("id") Long id,
                          @Validated @RequestBody Faculty faculty) {
        return facultyService.update(id, faculty);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFacultyById(@Positive @PathVariable("id") Long id) {
        facultyService.delete(id);
    }
}
