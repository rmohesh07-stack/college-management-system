package com.example.collegemanagementsystem.service;


import com.example.collegemanagementsystem.entity.Department;

import com.example.collegemanagementsystem.exception.DepartmentNotFound;
import com.example.collegemanagementsystem.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getAllDepartments(){
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(int id){
        return departmentRepository.findById(id).orElseThrow(()->new DepartmentNotFound("Department not Found"));
    }

    public Department addDepartment(Department department){
        return departmentRepository.save(department);
    }

    public Department updateDepartment( Department department){
        return departmentRepository.save(department);
    }

    public void deleteDepartmentById(int id){

        departmentRepository.deleteById(id);
    }



}
