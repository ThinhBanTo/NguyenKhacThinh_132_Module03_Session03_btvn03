package com.example.coursemanagementsystem.repositories.impl;

import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.repositories.IInstructorRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepo implements IInstructorRepo {
    List<Instructor> Instructors= new ArrayList<>();

    @Override
    public List<Instructor> findAll() {
        return Instructors;
    }

    @Override
    public Instructor findById(Integer id) {
        if (Instructors==null)return null;
        return Instructors.stream().filter(Instructor -> Instructor.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Instructor create(Instructor Instructor) {
        Instructors.add(Instructor);
        return Instructor;
    }

    @Override
    public Instructor update(Integer id, Instructor Instructor) {
        if  (Instructors==null)return null;
        Instructor Instructor1 = findById(id);
        if (Instructor1 == null){
            return null;
        }
        Instructors.remove(Instructor1);
        Instructors.add(Instructor);
        return Instructor;
    }

    @Override
    public Instructor deleteById(Integer id) {
        if  (Instructors==null)return null;
        Instructor Instructor = findById(id);
        if (Instructor == null){
            return null;
        }
        Instructors.remove(Instructor);
        return Instructor;
    }
}
