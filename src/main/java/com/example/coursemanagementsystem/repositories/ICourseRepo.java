package com.example.coursemanagementsystem.repositories;

import com.example.coursemanagementsystem.models.Course;

import java.util.List;

public interface ICourseRepo {
    List<Course> findAll();
    Course findById(Integer id);
    Course create(Course course);
    Course update(Integer id, Course course);
    Course deleteById(Integer id);
}
