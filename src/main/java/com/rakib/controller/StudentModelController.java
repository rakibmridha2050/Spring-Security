package com.rakib.controller;


import com.rakib.entity.StudentModel;
import com.rakib.service.StudentModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentModelController {


    private final StudentModelService studentModelService;

    // Create
    @PostMapping
    public ResponseEntity<StudentModel> createStudent(@RequestBody StudentModel student) {
        StudentModel saved = studentModelService.saveStudent(student);
        return ResponseEntity.ok(saved);
    }

    // Get All
    @GetMapping
    public ResponseEntity<List<StudentModel>> getAllStudents() {
        return ResponseEntity.ok(studentModelService.getAllStudent());
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentModel> getStudentById(@PathVariable Long id) {
        return studentModelService.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }



    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentModelService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }



}
