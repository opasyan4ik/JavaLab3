package com.example.demo.controller;

import com.example.demo.model.Course;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private List<Course> courses = new ArrayList<>();

    public CourseController() {
        courses.add(new Course(1L, "Java Basic", 20));
        courses.add(new Course(2L, "Java Advanced", 60));
        courses.add(new Course(3L, "Spring Boot", 30));
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courses;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        Course courseToDelete = null;
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                courseToDelete = c;
                break;
            }
        }

        if (courseToDelete == null) {
            return ResponseEntity.notFound().build();
        }
        if (courseToDelete.getDuration() > 40) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        courses.remove(courseToDelete);
        return ResponseEntity.noContent().build();
    }
}