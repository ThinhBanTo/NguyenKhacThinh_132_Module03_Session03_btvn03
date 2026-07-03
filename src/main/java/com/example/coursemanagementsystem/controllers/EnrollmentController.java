package com.example.coursemanagementsystem.controllers;

import com.example.coursemanagementsystem.models.Enrollment;
import com.example.coursemanagementsystem.repositories.impl.EnrollmentRepo;
import com.example.coursemanagementsystem.services.IEnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("enrollments")
public class EnrollmentController {
    private final IEnrollmentService enrollmentService;

    public EnrollmentController( IEnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }
    @GetMapping
    public ResponseEntity<List<Enrollment>> findAll() {
        return ResponseEntity.ok(enrollmentService.getAll());
    }
    @GetMapping("{id}")
    public ResponseEntity<Enrollment> findById(@PathVariable Integer id) {
        Enrollment enrollment = enrollmentService.getById(id);
        if (enrollment == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(enrollment);
    }
    @PostMapping
    public ResponseEntity<Enrollment> create(@RequestBody Enrollment enrollment) {
        Enrollment enrollment1 = enrollmentService.create(enrollment);
        if (enrollment1 == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollment1);
    }
    @PutMapping("{id}")
    public ResponseEntity<Enrollment> update(@PathVariable Integer id, @RequestBody Enrollment enrollment) {
        Enrollment enrollment1 = enrollmentService.update(id, enrollment);
        if (enrollment1 == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(enrollment1);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Enrollment> delete(@PathVariable Integer id) {
        Enrollment enrollment1 = enrollmentService.deleteById(id);
        if (enrollment1 == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(enrollment1);
    }

}
