package aman.example.apoIntroductionDemo.service;

import aman.example.apoIntroductionDemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    // YE HAMARA METHOD H TARGET
    public Student  createStudent(Student student) {
        System.out.println("student saved");
        throw new RuntimeException("some thing went wrong");
//        return student;
    }

    public String dummyMethod(String s) {
        System.out.println("dummyMethod called");
        return s;
    }
}
