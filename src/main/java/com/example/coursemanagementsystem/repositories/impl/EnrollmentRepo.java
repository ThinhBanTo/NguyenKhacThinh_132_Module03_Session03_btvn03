package com.example.coursemanagementsystem.repositories.impl;

import com.example.coursemanagementsystem.models.Enrollment;
import com.example.coursemanagementsystem.repositories.IEnrollmentRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepo implements IEnrollmentRepo {
    List<Enrollment> Enrollments= new ArrayList<>();

    @Override
    public List<Enrollment> findAll() {
        return Enrollments;
    }

    @Override
    public Enrollment findById(Integer id) {
        if (Enrollments==null)return null;
        return Enrollments.stream().filter(Enrollment -> Enrollment.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Enrollment create(Enrollment Enrollment) {
        Enrollments.add(Enrollment);
        return Enrollment;
    }

    @Override
    public Enrollment update(Integer id, Enrollment Enrollment) {
        if  (Enrollments==null)return null;
        Enrollment Enrollment1 = findById(id);
        if (Enrollment1 == null){
            return null;
        }
        Enrollments.remove(Enrollment1);
        Enrollments.add(Enrollment);
        return Enrollment;
    }

    @Override
    public Enrollment deleteById(Integer id) {
        if  (Enrollments==null)return null;
        Enrollment Enrollment = findById(id);
        if (Enrollment == null){
            return null;
        }
        Enrollments.remove(Enrollment);
        return Enrollment;
    }
}
