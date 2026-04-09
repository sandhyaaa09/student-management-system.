package com.sandhya.studentapp.service;

import com.sandhya.studentapp.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    List<Student> list = new ArrayList<>();

    public List<Student> getAllStudents() {
        return list;
    }

    public void addStudent(Student s) {
        list.add(s);
    }
}
