package com.fsd07.service;

import com.fsd07.model.Course;
import com.fsd07.model.Student;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentService {
    private final Map<String, Student> students = new HashMap<>();

    public StudentService() {
        // TODO - remove before flight
        subscribeStudent(new Student("001", "John Doe", "johndoe@gmail.com", new Date(01 / 01 / 2000)));
        subscribeStudent(new Student("002", "May Fair", "mayfair@gmail.com", new Date(02 / 02 / 2010)));
        subscribeStudent(new Student("003", "Steve Smith", "stevesmith@gmail.com", new Date(03 / 03 / 2015)));
    }

    public void subscribeStudent(Student student) {
        students.put(student.getId(), student);
    }

    public Student findStudent(String studentId) {
        if (students.containsKey(studentId)) {
            return students.get(studentId);
        }
        return null;
    }

    public boolean isSubscribed(String studentId) {
        // TODO implement this method
        return findStudent(studentId) != null;
    }

    public void showSummary() {
        // TODO implement
        System.out.println("Enrolled Students");
        for (String key : students.keySet()) {
            Student student = students.get(key);
            System.out.println("Student: " + student);

            List<Course> enrolledCourses = student.getApprovedCourses();
            if (enrolledCourses.size() > 0) {
                System.out.println("  Enrolled Course(s)");
                for (Course course : enrolledCourses)
                    System.out.println("  " + course);
            } else {
                System.out.println("- No courses enrolled.");
            }
            System.out.println();
        }
    }

    public void enrollToCourse(String studentId, Course course) {
        if (students.containsKey(studentId)) {
            students.get(studentId).enrollToCourse(course);
        }
    }

    // TODO - gradeStudent
    public void gradeStudent(String studentId, Course course) {
        // find student by id
        Student student = students.get(studentId);

        // pass the course credit to student to be added
        student.setGrade(course.getCredits());

        System.out.println("Total grade of student: "
                + studentId + " is " + student.getGrade());

    }

}
