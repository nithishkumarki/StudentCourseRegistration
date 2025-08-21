package com.example.StudentCourseRegistration.controller;

import com.example.StudentCourseRegistration.model.Course;
import com.example.StudentCourseRegistration.model.CourseRegistry;
import com.example.StudentCourseRegistration.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins="http://localhost:63342")
public class CourseController {
    @Autowired
    CourseService courseService;

    @GetMapping("courses")
    List<Course> availableCourses() {
        return courseService.availableCourses();
    }

    @GetMapping("courses/endrolled")
    List<CourseRegistry> getEndrolledStudents() {
        return courseService.getEndrolledStudents();
    }

    @PostMapping("courses/endroll")
    String endrollStudent(@RequestParam("name") String name,
                          @RequestParam("emailId")String emailId,
                          @RequestParam("courseName")String courseName){
        courseService.endrollStudents(name,emailId,courseName);
        return "scuessfully endrolled mr/ms "+name;
    }



}
