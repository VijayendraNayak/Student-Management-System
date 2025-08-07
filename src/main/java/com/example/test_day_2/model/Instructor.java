package com.example.test_day_2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Name of the instructor cannot be empty")
    private String name;

    @OneToMany(mappedBy = "instructor", fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<Course> courses;

    public void addCourse(Course course){
        courses.add(course);
        course.setInstructor(this);
    }
    public void removeCourse(Course course){
        courses.remove(course);
        course.setInstructor(null);
    }
}
