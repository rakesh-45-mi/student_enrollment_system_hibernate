package org.example.service.impl;

import org.example.dto.StudentDTO;
import org.example.entity.Student;
import org.example.exception.DuplicateStudentException;
import org.example.exception.StudentNotFoundException;
import org.example.repository.StudentRepository;
import org.example.repository.impl.StudentRepositoryImpl;
import org.example.service.StudentService;
import org.example.util.MapperUtil;

import java.util.List;
import java.util.Objects;

public class StudentServiceImpl implements StudentService {
    private StudentRepository repository;
    public StudentServiceImpl(){
        this.repository=new StudentRepositoryImpl();
    }

    @Override
    public void saveStudents(StudentDTO studentDTO) throws DuplicateStudentException {
        Student student=repository.findOwner(studentDTO.getId());
        if(Objects.nonNull(student)){
            throw  new DuplicateStudentException("STUDENT ALREADY FOUND");

        }
        repository.saveOwner(MapperUtil.convertStudentDTOToStudentEntity(studentDTO));

    }

    @Override
    public StudentDTO findStudent(int studentId) throws StudentNotFoundException {
        Student student=repository.findOwner(studentId);
        if(Objects.isNull(student)){
            throw  new StudentNotFoundException("STUDENT NOT FOUND");

        }
       return MapperUtil.convertStudentEntityToStudentDTO(student);

    }

    @Override
    public void updateCoursetDetails(int studentId, String courseName) throws StudentNotFoundException {
        Student student=repository.findOwner(studentId);
        if(Objects.isNull(student)){
            throw  new StudentNotFoundException("STUDENT NOT FOUND");

        }
        repository.updatePetDetails(studentId,courseName);
    }

    @Override
    public void deleteStudent(int studentId) throws StudentNotFoundException {
        Student student=repository.findOwner(studentId);
        if(Objects.isNull(student)){
            throw  new StudentNotFoundException("STUDENT NOT FOUND");

        }
        repository.deleteOwner(studentId);

    }

}
