
package com.cvr.studentapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Long id;

    @NotBlank(message = "Course title is required")
    @Size(min = 2, max = 50, message = "Course title must be between 2 and 50 characters")
    private String title;

    @Min(value = 1, message = "Course credits must be at least 1")
    @Max(value = 11, message = "Course credits must not exceed 11")
    private int credits;

    public Course() {
    }

    public Course(String title, int credits) {
        this.title = title;
        this.credits = credits;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
}
