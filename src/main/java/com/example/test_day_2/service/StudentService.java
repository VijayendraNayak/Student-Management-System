package com.example.test_day_2.service;
import com.example.test_day_2.model.Course;
import com.example.test_day_2.model.Student;
import com.example.test_day_2.repository.CourseRepository;
import com.example.test_day_2.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(int id){
        return studentRepository.findById(id);
    }

    public void addStudent(Student student){
        studentRepository.save(student);
    }

    public void deleteStudent(int id){
        studentRepository.deleteById(id);
    }

    public Optional<List<Student>> getAllAdults(){
        return studentRepository.findByAgeGreaterThan(18);
    }

    public void enrollStudentInCourse(int studentId, int courseId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);

        if (studentOpt.isPresent() && courseOpt.isPresent()) {
            Student student = studentOpt.get();
            Course course = courseOpt.get();
            student.enroll(course);
            studentRepository.save(student);
        }
    }

    public void removeStudentFromCourse(int studentId, int courseId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);

        if (studentOpt.isPresent() && courseOpt.isPresent()) {
            Student student = studentOpt.get();
            Course course = courseOpt.get();
            student.exit(course);
            studentRepository.save(student);
        }
    }

    public Set<Course> getCoursesByStudent(int studentId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        return studentOpt.map(Student::getCourses).orElse(Set.of());
    }

    public List<Student> getStudentsByCourse(int courseId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        return courseOpt.map(Course::getStudents).orElse(List.of());
    }
}
