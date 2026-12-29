package com.cvr.studentapp.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cvr.studentapp.Repository.StudentRepository;
import com.cvr.studentapp.model.Course;
import com.cvr.studentapp.model.Student;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }
    public Optional<Student> findStudentById(long id) {
        return studentRepository.findById((int) id);
    }
    public Optional<Student> findStudentByName(String name) {
        return studentRepository.findByName(name);
    }
    public List<Student> findStudentsByAge(int age) {
        return studentRepository.findByAgeLessThanEqual(age);
    }

    public List<Student> findStudentsByCourse(Course course){
        return studentRepository.findByCourse(course);
    }

}
