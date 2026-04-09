package com.sandhya.studentapp.controller;

import com.sandhya.studentapp.model.Student;
import com.sandhya.studentapp.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    // GET
    @GetMapping
    public List<Student> getStudents() {
        return service.getAllStudents();
    }

    // POST
    @PostMapping
    public void addStudent(@RequestBody Student s) {
        service.addStudent(s);
    }
}
