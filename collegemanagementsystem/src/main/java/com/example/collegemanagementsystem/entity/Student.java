package com.example.collegemanagementsystem.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data   // for getter andd setter and has code as well as tostirng in defualt
public class Student {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;
@NotBlank
 private String name;
@NotBlank
@Email
 private String email;
@ManyToOne
@JoinColumn(name = "Dept_id")  // for naming the column not for joining and other usages
private Department department;


}
