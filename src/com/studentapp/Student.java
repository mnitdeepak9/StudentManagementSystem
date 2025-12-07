package com.studentapp;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
    private String name;
    private int age;
    private String studentId;
    private List<String> courses;

    public Student(int age, String studentId, String name) {
        courses = new ArrayList<String>();
        if(validateAge(age) && validateName(name)&& validateStudentId(studentId)) {
            this.age = age;
            this.studentId = studentId;
            this.name = name;
            //courses = new ArrayList<String>();
        }
    }

    public void enrollCourse(String course){
        if(validateCourseName(course)) {
            if(!courses.contains(course)) {
                courses.add(course);
                System.out.println("Student is enrolled to " + course + " successfully !!");
            }
            else{
                System.err.println("Student is already enrolled to the course "+course);
            }
        }
    }

    public void printStudentInfo(){
        System.out.println("==============Student Information=================");
        System.out.println("Student Name "+name);
        System.out.println("Student Age "+age);
        System.out.println("Student ID "+studentId);
        System.out.println("Student Enrolled Course "+courses);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", studentId='" + studentId + '\'' +
                ", courses=" + courses +
                '}';
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getStudentId() {
        return studentId;
    }

    public List<String> getCourses() {
        return courses;
    }

    public boolean validateAge(int age){
        if(age>19 && age<35){
            return true;
        }else{
            System.err.println(age +" is Invalid Age!! Student age needs to be 19 and 35");
            return false;
        }
    }

    public boolean validateName(String name){
        String nameRegex = "[a-zA-Z\\s]+$";
        Pattern namePattern = Pattern.compile(nameRegex);
        Matcher nameMatcher = namePattern.matcher(name);
        if(nameMatcher.matches())
            return true;
        else {
            System.err.println(name +" is Invalid Name!! Please enter alphabates only");
            return false;
        }
    }

    public  boolean validateStudentId(String studentId){
        String studentIdRegex = "S-\\d+$";   //S-123
        Pattern studentIdPattern = Pattern.compile(studentIdRegex);
        Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
        if(studentIdMatcher.matches())
            return true;
        else {
            System.err.println(studentId + " is Invalid Student ID!! Please enter in formate S-123");
            return false;
        }
    }

    public  boolean validateCourseName(String course){
        if(course.equalsIgnoreCase("java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("DevOps"))
            return true;
        else {
            System.err.println(course+" is Invalid Course !! Please select course from the list [Java, dsa, devOps]");
            return false;
        }
    }
}
