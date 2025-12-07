package com.studentapp;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("*****Student Management System****");

        Student s1;
        s1 = new Student(34, "S-123", "Kajal");
        s1.enrollCourse("java");
        s1.enrollCourse("javad");
        s1.enrollCourse("devops");
        System.out.println(s1);

        s1.printStudentInfo();

        Student s2 = new Student(25, "S-112", "Deepak");
        s2.enrollCourse("Devops");
        s2.printStudentInfo();

        Student s3 = new Student(33, "S-134", "DN");
        s3.enrollCourse("");
        s3.printStudentInfo();

    }
}
