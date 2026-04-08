package com.project.career.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.project.career.model.Student;
import com.project.career.repository.StudentRepository;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @PostMapping("/register")
    public Student register(@RequestBody Student student) {
        return repo.save(student);
    }
}