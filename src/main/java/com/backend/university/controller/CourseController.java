package com.backend.university.controller;

import com.backend.university.dto.CoursePatchRequestDto;
import com.backend.university.dto.CourseResponseDto;
import com.backend.university.entity.Course;
import com.backend.university.service.CourseService;
import jakarta.validation.constraints.Positive;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static java.util.Arrays.stream;
import java.util.Map;

@RestController
@RequestMapping("/course") //db/university/api
@Slf4j
public class CourseController {
    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<CourseResponseDto> getCourses() {
        log.debug("Geting all courses");

        return courseService
                .getAll()
                .stream()
                .map((Course course) -> new CourseResponseDto(
                course.getName(),
                course.getCode(),
                course.getCredit(),
                course.getDepartment() ==null ? "" :course.getDepartment().getName()
                ))
                .toList();
    }

    @GetMapping("/{id}")
    public Course findCourseById(@Positive @PathVariable("id") Long id) {
        log.debug("Getting course by ID {}...", id);
        return courseService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Course createCourse(@Validated @RequestBody Course course) {
        log.debug("Saving the course...");
        return courseService.create(course);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourseById(@Positive @PathVariable("id") Long id) {
        courseService.deleteById(id);
    }

    @PutMapping("/{id}")
    public Course replaceOrCreate(@Positive @PathVariable("id") Long id,
                                  @Validated @RequestBody Course course) {
        return courseService.replaceOrCreate(id, course);
    }

    @PatchMapping("/{id}")
    public Course update(@Positive @PathVariable("id") Long id,
                         @Validated @RequestBody CoursePatchRequestDto courseDto){

        Course course = new Course();
        if (courseDto.getName() != null)
            course.setName(courseDto.getName());
        if (courseDto.getCode() != null)
            course.setCode(courseDto.getCode());
        if (courseDto.getCredit() != null)
            course.setCredit(courseDto.getCredit());

        return courseService.update(id, course);

    }
}




