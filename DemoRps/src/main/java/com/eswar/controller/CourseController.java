package com.eswar.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {

    @GetMapping("/course")
    public String getCourse() {
        return "Course API";
    }

    @GetMapping("/course/name")
    public String getName() {
        return "Course: Full Stack";
    }

    @GetMapping("/course/id")
    public String getId() {
        return "ID: 401";
    }

    @GetMapping("/course/duration")
    public String getDuration() {
        return "Duration: 6 months";
    }

    @GetMapping("/course/fee")
    public String getFee() {
        return "Fee: 30000";
    }
}