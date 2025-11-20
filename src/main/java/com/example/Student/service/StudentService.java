package com.example.crudtest.service;

import com.example.crudtest.entity.Student;
import com.example.crudtest.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student create(Student student) {
        return repository.save(student);
    }

    public Student updateWorking(Long id, boolean working) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        student.setWorking(working);
        return repository.save(student);
    }

    public List<Student> getAll() {
        return repository.findAll();
    }
}