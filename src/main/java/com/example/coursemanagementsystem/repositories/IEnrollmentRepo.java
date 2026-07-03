package com.example.coursemanagementsystem.repositories;

import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Enrollment;

import java.util.List;

public interface IEnrollmentRepo {
    List<Enrollment> findAll();
    Enrollment findById(Integer id);
    Enrollment create(Enrollment enrollment);
    Enrollment update(Integer id, Enrollment enrollment);
    Enrollment deleteById(Integer id);
}
