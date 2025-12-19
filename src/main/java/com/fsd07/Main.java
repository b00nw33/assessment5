package com.fsd07;

import com.fsd07.model.Course;
import com.fsd07.model.Student;
import com.fsd07.service.CourseService;
import com.fsd07.service.StudentService;
import com.fsd07.utils.PrinterHelper;

import java.text.ParseException;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.Date;

public class Main {

    public static void main(String[] args)
            throws ParseException {
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();

        // TODO: remove before flight
        populateStudentCourse(studentService, courseService, "INTRO-CS-1", "001");
        populateStudentCourse(studentService, courseService, "INTRO-CS-1", "002");
        populateStudentCourse(studentService, courseService, "INTRO-CS-1", "003");
        populateStudentCourse(studentService, courseService, "INTRO-CS-2", "001");
        populateStudentCourse(studentService, courseService, "INTRO-CS-2", "002");
        populateStudentCourse(studentService, courseService, "INTRO-CS-3", "002");
        populateStudentCourse(studentService, courseService, "INTRO-CS-3", "003");
        populateStudentCourse(studentService, courseService, "INTRO-WEB-1", "001");

        Scanner scanner = new Scanner(System.in);
        int option = 0;
        do {
            PrinterHelper.showMainMenu();
            option = scanner.nextInt();
            switch (option) {
                case 1:
                    registerStudent(studentService, scanner);
                    break;
                case 2:
                    findStudent(studentService, scanner);
                    break;
                case 3:
                    gradeStudent(studentService, scanner);
                    break;
                case 4:
                    enrollStudentToCourse(studentService, courseService, scanner);
                    break;
                case 5:
                    showStudentsSummary(studentService, scanner);
                    break;
                case 6:
                    showCoursesSummary(courseService, scanner);
                    break;
            }
        } while (option != 7);
    }

    // TODO: remove before flight
    private static void populateStudentCourse(StudentService studentService, CourseService courseService,
            String courseId, String studentId) {
        courseService.enrollStudent(courseId, studentService.findStudent(studentId));
        studentService.enrollToCourse(studentId, courseService.getCourse(courseId));
        return;
    }

    private static void enrollStudentToCourse(StudentService studentService, CourseService courseService,
            Scanner scanner) {
        System.out.println("Insert student ID");
        String studentId = scanner.next();
        Student student = studentService.findStudent(studentId);
        if (student == null) {
            System.out.println("Invalid Student ID");
            return;
        }
        System.out.println(student);
        System.out.println("Insert course ID");
        String courseId = scanner.next();
        Course course = courseService.getCourse(courseId);
        if (course == null) {
            System.out.println("Invalid Course ID");
            return;
        }
        System.out.println(course);
        courseService.enrollStudent(courseId, student);
        studentService.enrollToCourse(studentId, course);
        System.out.println("Student with ID: " + studentId + " enrolled successfully to " + courseId);

    }

    private static void showCoursesSummary(CourseService courseService, Scanner scanner) {
        courseService.showSummary();
    }

    private static void showStudentsSummary(StudentService studentService, Scanner scanner) {
        studentService.showSummary();
    }

    private static void gradeStudent(StudentService studentService, Scanner scanner) {
        // TODO implement studentService.gradeStudent();
        System.out.println("Enter student ID: ");
        String studentId = scanner.next();
        Student student = studentService.findStudent(studentId);
        if (student != null) {
            System.out.println("Enter course code: ");
            String courseCode = scanner.next();
            Boolean courseFound = student.isCourseApproved(courseCode);

            if (courseFound) {
                Course courseToGrade = null;

                for (Course c : student.getApprovedCourses()) {
                    if (c.getCode().equals(courseCode)) {
                        courseToGrade = c;
                    }
                }
                studentService.gradeStudent(studentId, courseToGrade);
            } else {
                System.out.println("Course with Code" + courseCode + " not found.");
            }
        } else {
            System.out.println("Student with Id = " + studentId + " not found");
        }
    }

    private static void findStudent(StudentService studentService, Scanner scanner) {
        System.out.println("Enter student ID: ");
        String studentId = scanner.next();
        Student student = studentService.findStudent(studentId);
        if (student != null) {
            System.out.println("Student Found: ");
            System.out.println(student);

            // Format DOB only for display — simple and self-contained
            Date birthDate = student.getBirthDate();
            if (birthDate != null) {
                String dob = birthDate.toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate()
                        .format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                System.out.println("DOB: " + dob);
            } else {
                System.out.println("DOB: Not available");
            }
        } else {
            System.out.println("Student with Id = " + studentId + " not found");
        }
    }

    private static void registerStudent(StudentService studentService, Scanner scanner)
            throws ParseException {
        Student student = PrinterHelper.createStudentMenu(scanner);
        studentService.subscribeStudent(student);
    }
}
