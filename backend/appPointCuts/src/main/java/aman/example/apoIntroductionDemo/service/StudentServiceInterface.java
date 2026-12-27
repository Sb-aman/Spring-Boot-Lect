package aman.example.apoIntroductionDemo.service;

import aman.example.apoIntroductionDemo.dto.Student;
import org.springframework.stereotype.Component;

public interface StudentServiceInterface {
    Student createStudent(Student student);
    String getStudent(String s );
}
