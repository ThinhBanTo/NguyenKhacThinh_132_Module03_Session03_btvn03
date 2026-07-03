package com.example.coursemanagementsystem.repositories;

import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Instructor;

import java.util.List;

public interface IInstructorRepo {
    List<Instructor> findAll();
    Instructor findById(Integer id);
    Instructor create(Instructor instructor);
    Instructor update(Integer id, Instructor instructor);
    Instructor deleteById(Integer id);
}
