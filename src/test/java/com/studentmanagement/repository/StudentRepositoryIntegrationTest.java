
package com.studentmanagement.repository;

import com.studentmanagement.model.Student;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.transaction.annotation.Transactional;

import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
@Transactional
class StudentRepositoryIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:18");

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void shouldSaveAndRetrieveStudent() {

        Student student = new Student();

        student.setName("Integration Student");
        student.setEmail("integration@example.com");

        Student savedStudent =
                studentRepository.saveAndFlush(student);

        assertNotNull(savedStudent.getId());

        Student retrievedStudent =
                studentRepository.findById(
                        savedStudent.getId()
                ).orElseThrow();

        assertEquals(
                "Integration Student",
                retrievedStudent.getName()
        );

        assertEquals(
                "integration@example.com",
                retrievedStudent.getEmail()
        );
    }
}
