package com.example.demo.common.controller;

import com.example.demo.common.dto.StudentReq;
import com.example.demo.common.dto.StudentRes;
import com.example.demo.common.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Void> create(@RequestBody StudentReq studentReq){
        studentService.saveStudent(studentReq);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/all") // เรียกผ่าน: http://localhost:8080/api/student/all
    public ResponseEntity<List<StudentRes>> getAllStudents(){
        List<StudentRes> students = studentService.findAll();
        return ResponseEntity.ok(students);
    }

    @GetMapping("get-by-id/{id}")
    public ResponseEntity<StudentRes> getById(@PathVariable Long id){
        StudentRes studentRes = studentService.findById(id);
        return ResponseEntity.ok(studentRes);
    }
}