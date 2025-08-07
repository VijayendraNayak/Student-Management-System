package com.example.test_day_2.controller;

import com.example.test_day_2.model.Course;
import com.example.test_day_2.model.Instructor;
import com.example.test_day_2.model.Student;
import com.example.test_day_2.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService CourseService;

    @GetMapping
    public List<Course> getAll(){
        return CourseService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Course> getById(@PathVariable int id){
        return CourseService.getById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void addCourse(@Valid @RequestBody Course Course){
        CourseService.addCourse(Course);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void deleteCourse(@PathVariable int id){
        CourseService.deleteCourse(id);
    }

    @GetMapping("/{courseId}/students")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_INSTRUCTOR')")
    public List<Student> getStudentsInCourse(@PathVariable int courseId) {
        return CourseService.getCourseStudents(courseId);
    }

    @GetMapping("/{courseId}/instructor")
    public Optional<Instructor> getInstructorOfCourse(@PathVariable int courseId) {
        return CourseService.getCourseInstructor(courseId);
    }

    @PostMapping("/{courseId}/instructor/{instructorId}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void assignInstructorToCourse(@PathVariable int courseId, @PathVariable int instructorId) {
        CourseService.AssignInstructorToCourse(courseId, instructorId);
    }
}
