package com.example.collegemanagementsystem.service;


import com.example.collegemanagementsystem.entity.Student;
import com.example.collegemanagementsystem.exception.StudentsNotFoundException;
import com.example.collegemanagementsystem.repository.StudentRepository;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;


    public List<Student> getAllStudents(){
        return studentRepository.findAll();

    }
    public Student getStudentById( int id){
        return studentRepository.findById(id).orElseThrow(()->new StudentsNotFoundException("Student not Found"));

     }
    public Student insertStudent( Student student){
        return studentRepository.save(student);
     }

    public void updateStudent(  Student student) {
     studentRepository.save(student);
    }

    public void deleteStudent( int id){
        studentRepository.deleteById(id);
    }



}
