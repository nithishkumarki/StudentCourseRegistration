package com.example.StudentCourseRegistration.service;

import com.example.StudentCourseRegistration.model.Course;
import com.example.StudentCourseRegistration.model.CourseRegistry;
import com.example.StudentCourseRegistration.repository.CourseRegistryRepository;
import com.example.StudentCourseRegistration.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService
{
    @Autowired
  CourseRepository courseRepository;
    @Autowired
    CourseRegistryRepository courseRegistryRepository;

    public List<Course> availableCourses()
    {
            return courseRepository.findAll();
    }

    public List<CourseRegistry> getEndrolledStudents()
    {
          return  courseRegistryRepository.findAll();
    }

    public void endrollStudents(String name, String emailId, String courseName) {

        CourseRegistry cs=new CourseRegistry(name,emailId,courseName);
        courseRegistryRepository.save(cs);

    }
}
