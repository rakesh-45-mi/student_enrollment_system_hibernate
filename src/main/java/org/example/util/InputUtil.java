package org.example.util;

import org.example.dto.StudentDTO;
import org.example.enums.Course_Type;
import org.example.enums.Gender;
import org.example.enums.Grade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class InputUtil {
    public static int acceptMenuOption(Scanner sc) {
        System.out.println("1 to add new Student.");
        System.out.println("2 to fetch Student details");
        System.out.println("3 to update course details of Student");
        System.out.println("4 to delete Student details.");

        int menuOption = sc.nextInt();
        sc.nextLine();
        if (menuOption == 1 || menuOption == 2 || menuOption == 3 || menuOption == 4) {
            return menuOption;
        } else {
            return acceptMenuOption(sc);
        }
    }
    public static boolean wantToContinue(Scanner sc) {
        System.out.println("Press Y to continue and N to exit.");
        char choice = sc.next().toUpperCase().charAt(0);
        return 'Y' == choice;
    }
    public static StudentDTO acceptStudentDetailsToSave(Scanner sc){
        try{
            StudentDTO studentDTO=new StudentDTO();
            System.out.print("Enter the First Name: ");
            studentDTO.setFirst_name(sc.nextLine());
            System.out.print("Enter the Last Name: ");
            studentDTO.setLast_name(sc.nextLine());
            System.out.print("Enter the gender(M/F): ");
            studentDTO.setGender(Gender.valueOf(sc.nextLine().toUpperCase()));
            System.out.print("Enter the City: ");
            studentDTO.setCity(sc.nextLine());
            System.out.print("Enter the State: ");
            studentDTO.setState(sc.nextLine());
            System.out.print("Enter the Mobile Number: ");
            studentDTO.setMobile_number(sc.nextLine());
            System.out.print("Enter the Email: ");
            studentDTO.setEmail_id(sc.nextLine());
            System.out.print("Enter the Course Id: ");
            studentDTO.setCourse_id(sc.nextInt());
            sc.nextLine();
            System.out.print("Enter the Course Name: ");
            studentDTO.setCourse_name(sc.nextLine());
            System.out.print("Enter the Enrollment_Date: ");
            String enrollment_date=sc.nextLine();
            studentDTO.setEnrollment_date(convertStringToDate(enrollment_date));
            System.out.println("Enter the Course Type: ");
            studentDTO.setCourse_type(Course_Type.valueOf(sc.nextLine().toUpperCase()));
            System.out.print("Enter the Grade: ");
            studentDTO.setGrade(Grade.valueOf(sc.nextLine().toUpperCase()));
            return studentDTO;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return acceptStudentDetailsToSave(sc);
        }
    }
    private static LocalDate convertStringToDate(String enrollmentDate) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return LocalDate.parse(enrollmentDate, format);
    }
    public static int studentIdToOperate(Scanner sc) {
        System.out.print("Enter id of Student:");
        return sc.nextInt();
    }

    public static String studentDetailsToUpdateCourseName(Scanner sc) {
        System.out.print("Enter updated Course Name of Student:");
        return sc.next();
    }





}
