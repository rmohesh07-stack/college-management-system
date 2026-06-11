package com.example.collegemanagementsystem.repository;

import com.example.collegemanagementsystem.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface DepartmentRepository  extends JpaRepository<Department,Integer> {
}
