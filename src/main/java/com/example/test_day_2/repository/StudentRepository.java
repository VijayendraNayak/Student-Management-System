package com.example.test_day_2.repository;

import com.example.test_day_2.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Integer> {
    Optional<List<Student>> findByAgeGreaterThan(int age);
}
