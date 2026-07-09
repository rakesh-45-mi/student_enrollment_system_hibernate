package org.example.main;


import org.example.dto.StudentDTO;
import org.example.service.StudentService;
import org.example.service.impl.StudentServiceImpl;
import org.example.util.InputUtil;


import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }
public  void run(){
    StudentService service = new StudentServiceImpl();
    System.out.println("Welcome to Student Management");
        try(
    Scanner sc = new Scanner(System.in))

    {
        do {
            int choice = InputUtil.acceptMenuOption(sc);
            switch (choice) {
                case 1:
                    System.out.println("Enter the Student Details");
                    service.saveStudents(InputUtil.acceptStudentDetailsToSave(sc));
                    System.out.println("Student Details Saved SuccessFully......");
                    break;

            }

        } while (InputUtil.wantToContinue(sc));

    } catch(
    Exception e)

    {
        System.out.println(e.getMessage());
    }
}
}
