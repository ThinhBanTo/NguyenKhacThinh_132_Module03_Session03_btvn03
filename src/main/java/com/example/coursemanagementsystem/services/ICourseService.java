package com.example.coursemanagementsystem.services;

import com.example.coursemanagementsystem.models.Course;

import java.util.List;

public interface ICourseService {
    List<Course> getAll();

    Course getById(Integer id);

    Course create(Course course);

    Course update(Integer id, Course course);

    Course deleteById(Integer id);
}
