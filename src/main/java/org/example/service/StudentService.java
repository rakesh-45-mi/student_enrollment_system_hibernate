package org.example.service;

import org.example.dto.StudentDTO;
import org.example.exception.DuplicateStudentException;
import org.example.exception.StudentNotFoundException;

import java.util.List;

public interface StudentService {
    void saveStudents(StudentDTO studentDTO) throws DuplicateStudentException;

    StudentDTO findStudent(int studentId) throws StudentNotFoundException;

    void updateCoursetDetails(int studentId, String courseName) throws StudentNotFoundException;

    void deleteStudent(int studentId) throws StudentNotFoundException;


}
