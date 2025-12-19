package com.fsd07.utils;

import com.fsd07.model.Student;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class PrinterHelper {

    public static void showMainMenu() {
        System.out.println("\n\n|--------------------------------------------------|");
        System.out.println("| Welcome to StudentGen                            |");
        System.out.println("|--------------------------------------------------|");
        System.out.println("| Select 1 option:                                 |");
        System.out.println("| . 1 Register Student                             |");
        System.out.println("| . 2 Find Student                                 |");
        System.out.println("| . 3 Grade Student                                |");
        System.out.println("| . 4 Enroll Student to Course                     |");
        System.out.println("| . 5 Show Students Summary                        |");
        System.out.println("| . 6 Show Courses Summary                         |");
        System.out.println("| . 7 Exit                                         |");
        System.out.println("|--------------------------------------------------|");
        System.out.print(">> ");
    }

    public static Student createStudentMenu(Scanner scanner)
            throws ParseException {
        System.out.println("\n\n|--------------------------------------------------|");
        System.out.println("| . 1 Register Student                             |");
        System.out.println("|--------------------------------------------------|");
        System.out.print("| Enter student name: ");
        String name = scanner.next();
        System.out.print("| Enter student ID: ");
        String id = scanner.next();
        System.out.print("| Enter student email: ");
        String email = scanner.next();
        System.out.print("| Enter student birth date(mm/dd/yyyy): ");
        DateFormat formatter = new SimpleDateFormat("mm/dd/yyyy");

        // TODO validate date format and catch exception to avoid crash
        Date birthDate = new Date();
        Boolean dateValidated = false;
        do {
            try {
                birthDate = formatter.parse(scanner.next());
                dateValidated = true;
            } catch (Exception e) {
                System.out.print("| Date not valid.\n| Please enter in format mm/dd/yyyy: ");
                // System.out.println("Error: " + e);
            }
        } while (!dateValidated);
        System.out.println("|--------------------------------------------------|");
        Student student = new Student(id, name, email, birthDate);
        System.out.println("Student successfully registered! ");
        System.out.println(student);
        return student;
    }

}
