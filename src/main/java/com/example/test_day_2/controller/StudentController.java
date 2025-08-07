package com.example.test_day_2.controller;

import com.example.test_day_2.model.Course;
import com.example.test_day_2.model.Student;
import com.example.test_day_2.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Student> getAll(){
        return studentService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Student> getStudentById(@PathVariable int id){
        return studentService.getStudentById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void addStudent(@Valid @RequestBody Student student){
        studentService.addStudent(student);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void deleteStudent(@PathVariable int id){
        studentService.deleteStudent(id);
    }

    @GetMapping("/adults")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Optional<List<Student>> getAllAdults(){
        System.out.println("getAllAdults endpoint accessed");
        return studentService.getAllAdults();
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping("/{studentId}/courses/{courseId}")
    public void enrollStudentInCourse(@PathVariable int studentId, @PathVariable int courseId) {
        studentService.enrollStudentInCourse(studentId, courseId);
    }

    @DeleteMapping("/{studentId}/courses/{courseId}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void removeStudentFromCourse(@PathVariable int studentId, @PathVariable int courseId) {
        studentService.removeStudentFromCourse(studentId, courseId);
    }

    @GetMapping("/{studentId}/courses")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_INSTRUCTOR')")
    public Set<Course> getCoursesByStudent(@PathVariable int studentId) {
        return studentService.getCoursesByStudent(studentId);
    }

    @GetMapping("/courses/{courseId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_INSTRUCTOR')")
    public List<Student> getStudentsByCourse(@PathVariable int courseId) {
        return studentService.getStudentsByCourse(courseId);
    }
}
