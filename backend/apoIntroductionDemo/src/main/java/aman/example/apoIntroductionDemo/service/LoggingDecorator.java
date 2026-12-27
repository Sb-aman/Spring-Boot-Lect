package aman.example.apoIntroductionDemo.service;

import aman.example.apoIntroductionDemo.controller.Student;
import aman.example.apoIntroductionDemo.repository.StudentRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class LoggingDecorator implements StudentService {

    private StudentServiceImpl studentSeviceImpl;
    public LoggingDecorator(StudentServiceImpl studentSeviceImpl) {
        this.studentSeviceImpl = studentSeviceImpl;
    }

    @Override
    public void createStudent(Student student){
       // logging related logic
        LoggingServiceUtil.logStart(
                "StudentServiceImpl" ,"createStudent");

        studentSeviceImpl.createStudent(student);

        LoggingServiceUtil.logEnd(
                "StudentServiceImpl" ,"createStudent");

    }
}
