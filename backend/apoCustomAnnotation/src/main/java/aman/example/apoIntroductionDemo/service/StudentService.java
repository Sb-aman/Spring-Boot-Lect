package aman.example.apoIntroductionDemo.service;

import aman.example.apoIntroductionDemo.annotation.TrackExecutionTime;
import aman.example.apoIntroductionDemo.controller.StudentController;
import aman.example.apoIntroductionDemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @TrackExecutionTime(
             warnAfter = 2000,
            operation = "create new student "
    )
    public Student createStudent(Student student) {
        System.out.println("Student saved");
        return student;
    }
     @TrackExecutionTime(
             warnAfter = 1500,
             operation = "get all student"
     )
    public String getMethod(String s) {
        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException ignored) {}
        System.out.println(s);
        return s;
    }
}
