package org.example.util;

import org.example.dto.StudentDTO;
import org.example.entity.Student;
import org.example.enums.Course_Type;
import org.example.enums.Gender;
import org.example.enums.Grade;

import java.time.LocalDate;

public class MapperUtil {

    public  static StudentDTO convertStudentEntityToStudentDTO(Student student){
        StudentDTO studentDTO=new StudentDTO();
        studentDTO.setFirst_name(student.getFirst_name());
        studentDTO.setLast_name(student.getLast_name());
        studentDTO.setGender(student.getGender());
        studentDTO.setCity(student.getCity());
        studentDTO.setState(student.getState());
        studentDTO.setMobile_number(student.getMobile_number());
        studentDTO.setEmail_id(student.getEmail_id());
        studentDTO.setCourse_id(student.getCourse_id());
        studentDTO.setCourse_name(student.getCourse_name());
        studentDTO.setEnrollment_date(student.getEnrollment_date());
        studentDTO.setCourse_type(student.getCourse_type());
        studentDTO.setGrade(student.getGrade());
        return studentDTO;
    }
    public static Student convertStudentDTOToStudentEntity(StudentDTO studentDTO){
        Student student=new Student();
        student.setFirst_name(studentDTO.getFirst_name());
        student.setLast_name(studentDTO.getLast_name());
        student.setGender(studentDTO.getGender());
        student.setCity(studentDTO.getCity());
        student.setState(studentDTO.getState());
        student.setMobile_number(studentDTO.getMobile_number());
        student.setEmail_id(studentDTO.getEmail_id());
        student.setCourse_id(studentDTO.getCourse_id());
        student.setCourse_name(studentDTO.getCourse_name());
        student.setEnrollment_date(studentDTO.getEnrollment_date());
        student.setCourse_type(studentDTO.getCourse_type());
        student.setGrade(studentDTO.getGrade());
        return student;
    }
}
