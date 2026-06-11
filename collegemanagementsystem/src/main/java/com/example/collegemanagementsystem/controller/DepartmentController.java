package com.example.collegemanagementsystem.controller;

import com.example.collegemanagementsystem.entity.Department;
import com.example.collegemanagementsystem.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;



 @GetMapping("/departments")
    public List<Department> getDepartments(){
     return departmentService.getAllDepartments();
    }

    @GetMapping("/departments/{id}")
    public Department getDepartment(@PathVariable int id){
     return departmentService.getDepartmentById(id);
    }

@PostMapping("/departments")
 public Department insertDepartment(@RequestBody Department department){
     return departmentService.addDepartment(department);


}
@PutMapping("/departments/{id}")
public Department modifyDepartment(@PathVariable int id, @RequestBody Department department ){
     department.setId(id);
     return departmentService.updateDepartment(department);
}




    @DeleteMapping("/departments/{id}")
    public void deleteDepartment(@PathVariable int id){
     departmentService.deleteDepartmentById(id);
    }



}
