package com.example.test_day_2.service;

import com.example.test_day_2.model.Course;
import com.example.test_day_2.model.Instructor;
import com.example.test_day_2.model.Student;
import com.example.test_day_2.repository.CourseRepository;
import com.example.test_day_2.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    public List<Course> getAll(){
        return courseRepository.findAll();
    }

    public Optional<Course> getById(int id){
        return courseRepository.findById(id);
    }

    public void addCourse(Course Course){
        courseRepository.save(Course);
    }

    public void deleteCourse(int id){
        courseRepository.deleteById(id);
    }

    public List<Student> getCourseStudents(int id) {
        Optional<Course> courseOpt = courseRepository.findById(id);
        if (courseOpt.isPresent()) {
            return courseOpt.get().getStudents();
        }
        return Collections.emptyList(); // Safely returns an immutable empty list
    }

    public Optional<Instructor> getCourseInstructor(int id){
        Optional<Course> courseOpt=courseRepository.findById(id);
        if(courseOpt.isPresent()) return Optional.ofNullable(courseOpt.get().getInstructor());
        return Optional.empty();
    }

    public void AssignInstructorToCourse(int courseId, int instructorId){
        Optional<Course> courseOpt=courseRepository.findById(courseId);
        Optional<Instructor> instructorOpt=instructorRepository.findById(instructorId);

        if(courseOpt.isPresent()&&instructorOpt.isPresent()){
            Course course=courseOpt.get();
            Instructor instructor=instructorOpt.get();
            course.setInstructor(instructor);
            instructor.addCourse(course);
            courseRepository.save(course);
        }
    }
}
