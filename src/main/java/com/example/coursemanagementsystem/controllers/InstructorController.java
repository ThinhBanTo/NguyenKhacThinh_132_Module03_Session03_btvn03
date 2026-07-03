package com.example.coursemanagementsystem.controllers;

import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.services.IInstructorService;
import jakarta.websocket.server.PathParam;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;

import java.util.List;

@RestController
@RequestMapping("instructors")
public class InstructorController {
    private final IInstructorService instructorService;

    public InstructorController(IInstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<List<Instructor>> findAll() {
        return ResponseEntity.ok(instructorService.getAll());
    }
    @GetMapping("{id}")
    public ResponseEntity<Instructor> findById(@PathVariable Integer id) {
        Instructor instructor = instructorService.getById(id);
        if (instructor == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(instructor);
    }
    @PostMapping
    public ResponseEntity<Instructor> create(@RequestBody Instructor instructor) {
        Instructor instructor1 = instructorService.create(instructor);
        if (instructor1 == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(instructor1);
    }
    @PutMapping("{id}")
    public ResponseEntity<Instructor> update(@PathVariable Integer id, @RequestBody Instructor instructor) {
        Instructor instructor1 = instructorService.update(id, instructor);
        if (instructor1 == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(instructor1);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Instructor> delete(@PathVariable Integer id) {
        Instructor instructor1 = instructorService.deleteById(id);
        if (instructor1 == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(instructor1);
    }
}
