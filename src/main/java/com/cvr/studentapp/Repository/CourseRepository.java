
package com.cvr.studentapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cvr.studentapp.model.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
