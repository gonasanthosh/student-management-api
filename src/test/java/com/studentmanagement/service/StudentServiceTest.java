package com.studentmanagement.service;

import com.studentmanagement.dto.StudentResponse;
import com.studentmanagement.exception.StudentNotFoundException;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void shouldReturnStudentById() {

        Student student = new Student(
                1L,
                "Santhosh",
                "gonasanthosh666@gmail.com"
        );

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        StudentResponse response =
                studentService.getStudentById(1L);

        assertEquals(1L, response.getId());
        assertEquals("Santhosh", response.getName());
        assertEquals(
                "gonasanthosh666@gmail.com",
                response.getEmail()
        );
    }

    @Test
    void shouldThrowExceptionWhenStudentDoesNotExist() {

        when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.getStudentById(999L)
        );
    }
}