package org.example.repository;

import org.example.entity.Student;

import java.util.List;


public interface StudentRepository {
    void saveOwner(Student student);

    Student findOwner(int studentId);

    void updatePetDetails(int studentId, String courseName);

    void deleteOwner(int studentId);


}

