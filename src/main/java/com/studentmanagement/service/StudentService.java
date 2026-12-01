package com.studentmanagement.service;

import com.studentmanagement.dto.StudentRequest;
import com.studentmanagement.dto.StudentResponse;
import com.studentmanagement.exception.StudentNotFoundException;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public List<StudentResponse> getStudents() {

        logger.info("Fetching all students");

        return studentRepository.findAll()
                .stream()
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getName(),
                        student.getEmail()
                ))
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id){

        Student student = studentRepository.findById(id).orElseThrow(()->
                new StudentNotFoundException("Student with "+ id + "Not Found" ));

        return new StudentResponse(student.getId(), student.getName(), student.getEmail());
    }

    @Transactional
    public StudentResponse addStudent(StudentRequest request) {

        Student student = new Student();

        student.setName(request.getName());
        student.setEmail(request.getEmail());

        Student savedStudent = studentRepository.save(student);

        return new StudentResponse(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getEmail()
        );
    }

    @Transactional
    public StudentResponse updateStudent(
            Long id,
            StudentRequest request) {

        Student student = studentRepository.findById(id).orElseThrow(()->
                new StudentNotFoundException("Student with id: " + id + " Not Found"));

        student.setName(request.getName());
        student.setEmail(request.getEmail());

        Student updatedStudent =
                studentRepository.save(student);

        return new StudentResponse(
                updatedStudent.getId(),
                updatedStudent.getName(),
                updatedStudent.getEmail()
        );
    }

    @Transactional
    public void deleteStudent(Long id){
        logger.info("Deleting Student with id {} ", id);

        Student student = studentRepository.findById(id).orElseThrow(()->
                new StudentNotFoundException("Student With id: " + id + " Not Found"));

        studentRepository.delete(student);
    }
}