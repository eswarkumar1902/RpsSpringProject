package com.eswar.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String getStudent() {
        return "Student API";
    }

    @GetMapping("/student/name")
    public String getName() {
        return "Name: Eswar";
    }

    @GetMapping("/student/id")
    public String getId() {
        return "ID: 101";
    }

    @GetMapping("/student/course")
    public String getCourse() {
        return "Course: Java";
    }

    @GetMapping("/student/college")
    public String getCollege() {
        return "College: ABC";
    }
}