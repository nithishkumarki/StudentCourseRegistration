package com.example.StudentCourseRegistration.repository;

import com.example.StudentCourseRegistration.model.CourseRegistry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRegistryRepository extends JpaRepository<CourseRegistry,Integer>
{
}
