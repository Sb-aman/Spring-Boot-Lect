package aman.example.jdbcdemo.service;

import aman.example.jdbcdemo.model.Student;
import aman.example.jdbcdemo.repository.StudentRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional // iska means puri hi complete hogi ya nhi hogi half not allowed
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

    if (student1 == null) {
        throw new RuntimeException("Student not found");
    }

    student1.setName(studentReq.getName());
    student1.setAge(studentReq.getAge());
    student1.setEmail(studentReq.getEmail());

    student1.getAddresses().clear();
    if (studentReq.getAddresses() != null) {
        student1.getAddresses().addAll(studentReq.getAddresses());
    }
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
