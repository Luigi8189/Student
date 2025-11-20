package com.example.crudtest;

import com.example.crudtest.entity.Student;
import com.example.crudtest.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class StudentServiceTest {

    @Autowired
    private StudentService service;

    @Test
    void testCreateStudent() {
        Student s = new Student();
        s.setName("Mario");
        s.setSurname("Rossi");
        s.setWorking(false);

        Student saved = service.create(s);
        assertNotNull(saved.getId());
    }

    @Test
    void testUpdateWorking() {
        Student s = new Student();
        s.setName("Luca");
        s.setSurname("Bianchi");
        s.setWorking(false);

        Student saved = service.create(s);
        Student updated = service.updateWorking(saved.getId(), true);

        assertTrue(updated.isWorking());
    }
}