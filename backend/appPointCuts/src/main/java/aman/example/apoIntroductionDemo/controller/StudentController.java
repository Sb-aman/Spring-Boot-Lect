package aman.example.apoIntroductionDemo.controller;

import aman.example.apoIntroductionDemo.dto.Student;
import aman.example.apoIntroductionDemo.service.StudentService;
import aman.example.apoIntroductionDemo.service.StudentServiceInterface;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentServiceInterface studentService;

    public StudentController(StudentServiceInterface studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student s = studentService.createStudent(student);
        return ResponseEntity.ok(s);
    }

    @GetMapping
    public ResponseEntity<String> getStudent() {
        String s = "All Student Data";
        return ResponseEntity.ok(studentService.getStudent(s));
    }
}
