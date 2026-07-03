package com.example.coursemanagementsystem.repositories.impl;

import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.repositories.ICourseRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepo implements ICourseRepo {
    List<Course> courses= new ArrayList<>();

    @Override
    public List<Course> findAll() {
        return courses;
    }

    @Override
    public Course findById(Integer id) {
        if (courses.isEmpty()) return null;
        return courses.stream().filter(course -> course.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Course create(Course course) {
        courses.add(course);
        return course;
    }

    @Override
    public Course update(Integer id, Course course) {
        if (courses.isEmpty()) return null;
        Course course1 = findById(id);
        if (course1 == null){
            return null;
        }
        courses.remove(course1);
        courses.add(course);
        return course;
    }

    @Override
    public Course deleteById(Integer id) {
        if (courses.isEmpty()) return null;
        Course course = findById(id);
        if (course == null){
            return null;
        }
        courses.remove(course);
        return course;
    }
}
