package com.example.StudentDemo.controller;

import com.example.StudentDemo.Entity.Student;
import com.example.StudentDemo.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service){
        this.service = service;
    }
    @PostMapping
    public Student addStudent(@RequestBody Student student){
        return service.saveStudent(student);
    }
    @GetMapping
    public List<Student> getStudents(){
        return service.getAllStudents();
    }

}
