package org.example.dto;


import lombok.Data;
import org.example.enums.Course_Type;
import org.example.enums.Gender;
import org.example.enums.Grade;

import java.time.LocalDate;
@Data
public class StudentDTO {
    private int id;
    private String first_name;
    private String last_name;
    private Gender gender;
    private String city;
    private String state;
    private String mobile_number;
    private String email_id;
    private int course_id;
    private String course_name;
    private LocalDate enrollment_date;
    private Course_Type course_type;
    private Grade grade;

}
