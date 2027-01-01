package aman.example.hibernateInternal.service;

import aman.example.hibernateInternal.model.Student;
import aman.example.hibernateInternal.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createStudent(Student student) {
        studentRepository.save(student);
    }

    @Transactional
    public Student getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    @Transactional
    public void updateStudent(Student studentReq, Long id) {
        Student student1 = studentRepository.findById(id);

        if(student1 == null) {
            throw new RuntimeException("Student not found");
        }

        //studentRepository.detach(student1);

        //student1 = studentRepository.attachAgain(student1);

        student1.setName(studentReq.getName());
        studentRepository.flush(); // ye manually bhi kar skte ho ya persistenceContext automatically kar deta  h

        student1.setAge(studentReq.getAge());
        studentRepository.flush();

        student1.setEmail(studentReq.getEmail());
        studentRepository.flush();
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id);

        if(student == null) {
            throw new RuntimeException("Student not found");
        }

        studentRepository.remove(student);
    }
}