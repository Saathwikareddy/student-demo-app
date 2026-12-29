
package com.cvr.studentapp.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cvr.studentapp.Service.CourseService;
import com.cvr.studentapp.exceptions.CourseNotFoundException;
import com.cvr.studentapp.model.Course;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Course Controller", description = "Controller for managing courses")
@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<Course> saveCourse(@RequestBody Course course) {
        Course savedCourse = courseService.saveCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCourse);
    }

    @GetMapping
    public ResponseEntity<List<Course>> findAllCourses() {
        List<Course> courses = courseService.findCourses();
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> findCourseById(@PathVariable Long id) {
        Course course = courseService.findCourseById(id)
                .orElseThrow(() -> new CourseNotFoundException(
                        "Course not found with id: " + id));

        return ResponseEntity.ok(course);
    }

    @ExceptionHandler(CourseNotFoundException.class)
    public ResponseEntity<String> handleCourseNotFoundException(
            CourseNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }
}
