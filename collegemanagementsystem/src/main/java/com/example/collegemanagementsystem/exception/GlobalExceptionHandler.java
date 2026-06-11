package com.example.collegemanagementsystem.exception;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentsNotFoundException.class)
    public String handleStudentNotFound(StudentsNotFoundException e){
        return e.getMessage();
    }
    @ExceptionHandler(DepartmentNotFound.class)
    public String handleDepartmentNotFoundException(DepartmentNotFound ex){
        return ex.getMessage();
    }
}
