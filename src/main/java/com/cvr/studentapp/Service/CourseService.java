
package com.cvr.studentapp.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cvr.studentapp.Repository.CourseRepository;
import com.cvr.studentapp.model.Course;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> findCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> findCourseById(Long id) {
        return courseRepository.findById(id);
    }
}
