package com.example.coursemanagementsystem.services.impl;

import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.repositories.IInstructorRepo;
import com.example.coursemanagementsystem.repositories.impl.InstructorRepo;
import com.example.coursemanagementsystem.services.IInstructorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService implements IInstructorService {
    private final IInstructorRepo instructorRepo;

    public InstructorService(IInstructorRepo instructorRepo) {
        this.instructorRepo = instructorRepo;
    }

    @Override
    public List<Instructor> getAll() {
        return instructorRepo.findAll();
    }

    @Override
    public Instructor getById(Integer id) {
        return instructorRepo.findById(id);
    }
    @Override
    public Instructor create(Instructor Instructor) {
        return instructorRepo.create(Instructor);
    }
    @Override
    public Instructor update(Integer id, Instructor Instructor) {
        return  instructorRepo.update(id, Instructor);
    }

    @Override
    public Instructor deleteById(Integer id) {
        return  instructorRepo.deleteById(id);
    }
}
