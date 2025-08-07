package com.example.test_day_2.controller;

import com.example.test_day_2.model.Course;
import com.example.test_day_2.model.Instructor;
import com.example.test_day_2.service.InstructorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/instructor")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    @GetMapping
    public List<Instructor> getAll(){
        return instructorService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Instructor> getById(@PathVariable int id){
        return instructorService.getById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void addInstructor(@Valid @RequestBody Instructor instructor){
        instructorService.addInstructor(instructor);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void deleteInstructor(@PathVariable int id){
        instructorService.deleteInstructor(id);
    }

    @PostMapping("/{instructorId}/courses/{courseId}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void assignCourseToInstructor(@PathVariable int instructorId, @PathVariable int courseId) {
        instructorService.addInstructorToCourse(instructorId, courseId);
    }

    @DeleteMapping("/{instructorId}/courses/{courseId}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void removeCourseFromInstructor(@PathVariable int instructorId, @PathVariable int courseId) {
        instructorService.removeInstructorFromCourse(instructorId, courseId);
    }

    @GetMapping("/{instructorId}/courses")
    public Optional<List<Course>> getCoursesByInstructor(@PathVariable int instructorId) {
        return instructorService.getInstructorCourses(instructorId);
    }
}
