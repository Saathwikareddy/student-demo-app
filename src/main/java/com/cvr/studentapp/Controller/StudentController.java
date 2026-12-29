package com.cvr.studentapp.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cvr.studentapp.Service.StudentService;
import com.cvr.studentapp.exceptions.StudentNotFoundException;
import com.cvr.studentapp.model.Student;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Student Controller", description = "API for managing students")
@RestController
@RequestMapping("/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
        Student res = studentService.saveStudent(student);
        return ResponseEntity.ok(res);
    }

    @GetMapping
    public ResponseEntity<List<Student>> findAllStudents() {
        List<Student> students = studentService.findAllStudents();
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> findStudentById(@PathVariable long id) {

        Optional<Student> student = studentService.findStudentById(id);

        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            throw new StudentNotFoundException(
                    "Student not found with id: " + id);
        }
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Student> findStudentByName(@PathVariable String name) {

        Optional<Student> student = studentService.findStudentByName(name);

        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            throw new StudentNotFoundException(
                    "Student not found with name: " + name);
        }
    }

    @GetMapping("/age/{age}")
    public ResponseEntity<List<Student>> findStudentsByAgeLessThanEqual(@PathVariable int age) {

        List<Student> students = studentService.findStudentsByAge(age);

        if (!students.isEmpty()) {
            return ResponseEntity.ok(students);
        } else {
            throw new StudentNotFoundException(
                    "No students found with age less than or equal to: " + age);
        }
    }

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<String> handleStudentNotFoundException(StudentNotFoundException ex) {

        return new ResponseEntity<>(
                ex.getMessage(), HttpStatus.NOT_FOUND);
    }
}