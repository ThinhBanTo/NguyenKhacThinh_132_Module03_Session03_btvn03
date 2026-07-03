package com.example.coursemanagementsystem.controllers;

import com.example.coursemanagementsystem.dto.ApiResponse;
import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.services.ICourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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
    public ResponseEntity<ApiResponse<List<Course>>> findAll() {
        List<Course> courses = courseService.getAll();
        if (courses.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(new ApiResponse<>(true,"List of courses successfully!",courses));
    }
    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<Course>> findById(@PathVariable Integer id) {
        Course course = courseService.getById(id);
        if (course == null)
            return new ResponseEntity<>(new ApiResponse<>(false,"Course not found!",null),HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(new ApiResponse<>(true,"Course successfully!",course));
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Course>> create(@RequestBody Course course) {
        Course course1 = courseService.create(course);
        if (course1 == null) {
            return new ResponseEntity<>(new ApiResponse<>(false,"Course cant be created!",null),HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"Create course successfully!",course));
    }
    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<Course>> update(@PathVariable Integer id, @RequestBody Course course) {
        Course course1 = courseService.update(id, course);
        if (course1 == null) return new  ResponseEntity<>(new ApiResponse<>(false,"Course not found!",null),HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(new ApiResponse<>(true,"Update course successfully!",course));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<Course>> delete(@PathVariable Integer id) {
        Course course1 = courseService.deleteById(id);
        if (course1 == null) return new ResponseEntity<>(new ApiResponse<>(false,"Course not found!",null),HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(new  ApiResponse<>(true,"Delete course successfully!",course1));
    }

}
