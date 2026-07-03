package com.example.coursemanagementsystem.controllers;

import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.services.ICourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("courses")
public class CourseController {
    private final ICourseService courseService;
    @Autowired
    public CourseController(ICourseService courseService) {
        this.courseService = courseService;
    }
    @GetMapping
    public ResponseEntity<List<Course>> findAll() {
        return ResponseEntity.ok(courseService.getAll());
    }
    @GetMapping("{id}")
    public ResponseEntity<Course> findById(@PathVariable Integer id) {
        Course course = courseService.getById(id);
        if (course == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(course);
    }
    @PostMapping
    public ResponseEntity<Course> create(@RequestBody Course course) {
        Course course1 = courseService.create(course);
        if (course1 == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(course1);
    }
    @PutMapping("{id}")
    public ResponseEntity<Course> update(@PathVariable Integer id, @RequestBody Course course) {
        Course course1 = courseService.update(id, course);
        if (course1 == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(course1);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Course> delete(@PathVariable Integer id) {
        Course course1 = courseService.deleteById(id);
        if (course1 == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(course1);
    }

}
