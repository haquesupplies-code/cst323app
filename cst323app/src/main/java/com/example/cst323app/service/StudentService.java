package com.example.cst323app.service;

import com.example.cst323app.entity.Student;
import com.example.cst323app.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> findAll() {
        logger.info("Fetching all students from database");
        return repository.findAll();
    }

    public Student findById(Long id) {
        logger.info("Fetching student with id: {}", id);
        return repository.findById(id).orElse(null);
    }

    public void save(Student student) {
        logger.info("Saving student: {} {}", student.getFirstName(), student.getLastName());
        repository.save(student);
    }

    public void deleteById(Long id) {
        logger.info("Deleting student with id: {}", id);
        repository.deleteById(id);
    }
}