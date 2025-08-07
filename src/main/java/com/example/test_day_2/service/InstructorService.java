package com.example.test_day_2.service;

import com.example.test_day_2.model.Course;
import com.example.test_day_2.model.Instructor;
import com.example.test_day_2.repository.CourseRepository;
import com.example.test_day_2.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorService {

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private CourseRepository courseRepository;

    public List<Instructor> getAll(){
        return instructorRepository.findAll();
    }

    public Optional<Instructor> getById(int id){
        return instructorRepository.findById(id);
    }

    public void addInstructor(Instructor instructor){
        instructorRepository.save(instructor);
    }

    public void deleteInstructor(int id){
        instructorRepository.deleteById(id);
    }

    public Optional<List<Course>> getInstructorCourses(int id){
        Optional<Instructor> instructorOpt=instructorRepository.findById(id);
        if(instructorOpt.isPresent()) return Optional.ofNullable(instructorOpt.get().getCourses());
        return Optional.empty();
    }

    public void removeInstructorFromCourse(int instructorId,int courseId){
        Optional<Instructor> instructorOpt=instructorRepository.findById(instructorId);
        Optional<Course> courseOpt=courseRepository.findById(courseId);
        if(courseOpt.isPresent()&&instructorOpt.isPresent()){
            Instructor instructor=instructorOpt.get();
            Course course=courseOpt.get();
            instructor.removeCourse(course);
            course.setInstructor(null);
            instructorRepository.save(instructor);
        }
    }

    public void addInstructorToCourse(int instructorId,int courseId){
        Optional<Instructor> instructorOpt=instructorRepository.findById(instructorId);
        Optional<Course> courseOpt=courseRepository.findById(courseId);
        if(courseOpt.isPresent()&&instructorOpt.isPresent()){
            Instructor instructor=instructorOpt.get();
            Course course=courseOpt.get();
            instructor.addCourse(course);
            course.setInstructor(instructor);
            instructorRepository.save(instructor);
        }
    }
}
