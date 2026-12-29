package com.cvr.studentapp.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cvr.studentapp.model.Course;
import com.cvr.studentapp.model.Student;

@Repository

public interface StudentRepository extends JpaRepository<Student, Integer> {
    Optional<Student> findByName(String name);
    List<Student> findByAgeLessThanEqual(int age);
    List<Student> findByCourse(Course course);
    
}
