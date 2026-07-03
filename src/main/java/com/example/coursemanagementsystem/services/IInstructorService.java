package com.example.coursemanagementsystem.services;

import com.example.coursemanagementsystem.models.Instructor;

import java.util.List;

public interface IInstructorService {
    List<Instructor> getAll();

    Instructor getById(Integer id);

    Instructor create(Instructor Instructor);

    Instructor update(Integer id, Instructor Instructor);

    Instructor deleteById(Integer id);
}
