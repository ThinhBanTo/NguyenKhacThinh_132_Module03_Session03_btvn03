package com.example.coursemanagementsystem.controllers;

import com.example.coursemanagementsystem.dto.ApiResponse;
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
    public ResponseEntity<ApiResponse<List<Instructor>>> findAll() {
        List<Instructor> Instructors = instructorService.getAll();
        if (Instructors.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(new ApiResponse<>(true,"List of Instructors successfully!",Instructors));
    }
    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<Instructor>> findById(@PathVariable Integer id) {
        Instructor Instructor = instructorService.getById(id);
        if (Instructor == null)
            return new ResponseEntity<>(new ApiResponse<>(false,"Instructor not found!",null),HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(new ApiResponse<>(true,"Instructor successfully!",Instructor));
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> create(@RequestBody Instructor Instructor) {
        Instructor Instructor1 = instructorService.create(Instructor);
        if (Instructor1 == null) {
            return new ResponseEntity<>(new ApiResponse<>(false,"Instructor cant be created!",null),HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"Create Instructor successfully!",Instructor));
    }
    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<Instructor>> update(@PathVariable Integer id, @RequestBody Instructor Instructor) {
        Instructor Instructor1 = instructorService.update(id, Instructor);
        if (Instructor1 == null) return new  ResponseEntity<>(new ApiResponse<>(false,"Instructor not found!",null),HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(new ApiResponse<>(true,"Update Instructor successfully!",Instructor));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<Instructor>> delete(@PathVariable Integer id) {
        Instructor Instructor1 = instructorService.deleteById(id);
        if (Instructor1 == null) return new ResponseEntity<>(new ApiResponse<>(false,"Instructor not found!",null),HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(new  ApiResponse<>(true,"Delete Instructor successfully!",Instructor1));
    }
}
