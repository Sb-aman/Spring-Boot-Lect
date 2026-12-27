package aman.example.apoIntroductionDemo.repository;

import aman.example.apoIntroductionDemo.controller.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {


    public void save(Student student) {
        System.out.println("student saved");
    }
}
