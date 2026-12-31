package aman.example.jdbcdemo.repository;

import aman.example.jdbcdemo.model.Student;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    // create
    public void save(Student student) {
        entityManager.persist(student); // ye automatic save kar dega
    }

    // read
    public Student findById(Long id) {
        return entityManager.find(Student.class, id);
    }

    // delete
    public void remove(Student student) {
        entityManager.remove(student);
    }
}