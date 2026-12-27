package aman.example.apoIntroductionDemo.service;

import aman.example.apoIntroductionDemo.dto.Student;
import jdk.jfr.Timestamp;import org.springframework.stereotype.Service;

@Service
public class StudentService implements StudentServiceInterface {

    // YE HAMARA METHOD H TARGET
//    @Timestamp
    @Override
    public Student  createStudent(Student student) {
        System.out.println("student saved");
//        throw new RuntimeException("some thing went wrong");
        return student;
    }


@Override
    public String getStudent(String s ) {
        System.out.println(s);
        return s;
    }
}
