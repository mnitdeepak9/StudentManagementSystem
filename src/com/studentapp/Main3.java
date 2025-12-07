package com.studentapp;

import java.util.*;

import static java.lang.System.exit;

public class Main3 {
    public static List<Student> studentList;
    public static Scanner scanner;
    public static void main(String[] args) {
        System.out.println("*****Student Management System****");
        studentList = new ArrayList<Student>();
        scanner=new Scanner(System.in);

        /*//Read input from Terminal
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the name of Student...");
        String name = scanner.next();  //If you want to input in string format, you will use next
        System.out.println("you have entered your name: "+name);

        //To read interger from console
        //The nextInt() method

        int age = scanner.nextInt();
        System.out.println("You have entered your age: "+age);*/

        while(true) {
        System.out.println("Select an Option...");
        System.out.println("1. Register a Student");
        System.out.println("2. Print student with Student ID");
        System.out.println("3. List All Student Information");
        System.out.println("4. List Information in Sorted Order");
        System.out.println("5. Exit");
            int option;
        try {
            option = scanner.nextInt();
        }catch (Exception e)
        {
            System.out.println("Please enter Numbers Only");
            option = scanner.nextInt();
        }

            switch (option) {
                case 1:
                    enrollStudent(scanner);
                    break;
                case 2:
                    findStudentById(scanner);
                    break;
                case 3:
                    printAllStudentsData();
                    break;
                case 4:
                    sortByName();
                    break;
                case 5:
                    exit(0);
                    break;
                default:
                    System.out.println("Invalid Option Selected... Enter between 1 to 5");

            }
        }
    }

    private static void printAllStudentsData() {
        if(studentList.size()>0) {
            System.out.println("==========Print All Students Data=======");
            for (Student student : studentList) {
                student.printStudentInfo();
            }
        }
        else
            System.out.println("Student List is Empty!! No student record is found.");
    }

    private static void findStudentById(Scanner scanner) {
        Student result=null ;
        System.out.println("Enter the Student ID: ");
        String studentId = scanner.next();
        try {
            result = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("No Data Found!"));
        }
        catch (Exception e){
            System.err.println("Student with ID "+studentId+" not found");
        }

        //return result;
    }

    private static void enrollStudent(Scanner scanner) {
        System.out.println("Enter Student Name");
        String studentName = scanner.next();

        System.out.println("Enter Student Age");
        int studentAge = scanner.nextInt();

        System.out.println("Enter Student Id");
        String studentId = scanner.next();

        Student newStudent = new Student(studentAge, studentId, studentName);
        studentList.add(newStudent);

        while(true) {
            System.out.println("Enter the course to be Enrolled!!...Type done to exit");

            String courseName = scanner.next();
            if(courseName.equalsIgnoreCase("Done"))
                break;
            newStudent.enrollCourse(courseName);

        }

        System.out.println("Student Added successfully in the List");
        newStudent.printStudentInfo();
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
