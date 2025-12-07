package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {
    public static List<Student> studentList;
    public static void main(String[] args) {
        System.out.println("*****Student Management System****");
        studentList = new ArrayList<Student>();

        Student s1;
        s1 = new Student(34, "S-123", "Kajal");
        s1.enrollCourse("java");
        s1.enrollCourse("javad");
        s1.enrollCourse("devops");


        Student s2 = new Student(25, "S-112", "Deepak");
        s2.enrollCourse("Devops");


        Student s3 = new Student(33, "S134", "xxx");
        s3.enrollCourse("java");

        Student s4 = new Student(31, "S14", "Riddhi");
        s3.enrollCourse("dsa");

        Student s5 = new Student(23, "S151", "Jaideep");
        s3.enrollCourse("dsa");


        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        studentList.add(s4);
        studentList.add(s5);


        Student result = findStudentById("S-123");
        System.out.println("Result is: "+ result);

        sortByName();
    }

    private static void sortByName() {
        Comparator<Student> studentNameComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());
        /*new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.getName().compareTo(o2.getName());
            }
        };*/

        Collections.sort(studentList, studentNameComparator);
        System.out.println("Object Compare Result w.r.t. Name is: \n"+studentList);
    }

    public static Student findStudentById(String studentId){

        Student result=null ;
        try {
            result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("No Data Found!"));
        }
        catch (Exception e){
            System.err.println("Student with ID "+studentId+" not found");
        }

        return result;
    }
}
