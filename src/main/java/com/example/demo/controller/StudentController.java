package com.example.demo.controller;

import com.example.demo.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(1L, "Alice", "Java"));
        students.add(new Student(2L, "Bob", "Python"));
        students.add(new Student(3L, "Charlie", "Java"));
    }

    // Пример: /students?course=Java
    @GetMapping
    public List<Student> getStudents(@RequestParam(required = false) String course) {
        if (course == null) {
            return students;
        }
        List<Student> filteredStudents = new ArrayList<>();
        for (Student s : students) {
            if (s.getCourse().equalsIgnoreCase(course)) {
                filteredStudents.add(s);
            }
        }

        return filteredStudents;
    }
}