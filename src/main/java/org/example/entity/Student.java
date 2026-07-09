package org.example.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.example.enums.Course_Type;
import org.example.enums.Gender;
import org.example.enums.Grade;
import java.time.LocalDate;


@Data
@Entity
@Table(name = "Student_Table")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private int id;
    @Column(name = "First_Name",nullable = false)
    private String first_name;
    @Column(name = "Last_Name",nullable = false)
    private String last_name;
    @Enumerated(value = EnumType.STRING)
    @Column(name="Gender",nullable = false)
    private Gender gender;
    @Column(name="City",nullable = false)
    private String city;
    @Column(name = "State",nullable = false)
    private String state;
    @Column(name = "Mobile_Number",nullable = false,length = 10)
    private String mobile_number;
    @Column(name = "Email_id",unique = true,nullable = false)
    private String email_id;
    @Column(name = "Course_Id",nullable = false)
    private int course_id;
    @Column(name = "Course_Name",nullable = false)
    private String course_name;
    @Column(name = "Enrollment_Date",nullable = false)
    private LocalDate enrollment_date;
    @Enumerated(value = EnumType.STRING)
    @Column(name = "Course_Type",nullable = false)
    private Course_Type course_type;
    @Enumerated(value = EnumType.STRING)
    @Column(name = "Grade",nullable = false)
    private Grade grade;
}
