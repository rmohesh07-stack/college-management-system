package com.example.collegemanagementsystem.controller;


import com.example.collegemanagementsystem.entity.Student;
import com.example.collegemanagementsystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService studentService;
    @GetMapping("/students")
    public List<Student> getStudents(){
        return studentService.getAllStudents();
    }
    @GetMapping("/students/{id}")
    public Student getById(@PathVariable int id){
        return studentService.getStudentById(id);
    }
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        return studentService.insertStudent(student);
    }
    @PutMapping("/students/{id}")
    public void modifyStudent(@PathVariable int id, @RequestBody Student student){
        student.setId(id);
        studentService.updateStudent(student);
    }
    @DeleteMapping("/students/{id}")
    public void removeStudent(@PathVariable int id){
        studentService.deleteStudent(id);
    }



}
