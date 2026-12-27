package aman.example.apoIntroductionDemo.service;

import aman.example.apoIntroductionDemo.controller.Student;
import aman.example.apoIntroductionDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements  StudentService{

    private StudentRepository studentRepository;

     public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
     }
    public void createStudent(Student student) {

         try {
             Thread.sleep(2000);
         }catch (InterruptedException e){};
     studentRepository.save(student);
    }
}
