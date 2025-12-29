package com.sms.ui;

import java.util.Scanner;
import com.sms.service.StudentService;
import com.sms.model.Student;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n- Student Management System -");
            System.out.println("1. Add Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll: ");
                    int roll = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    Student s = new Student(roll, name, marks);
                    service.addStudent(s);
                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    service.showAll();
                    break;

                case 3:
                    System.out.print("Enter Roll to Search: ");
                    int r = sc.nextInt();

                    Student found = service.searchStudent(r);
                    if (found != null) {
                        System.out.println(
                                "Roll: " + found.getRoll() +
                                ", Name: " + found.getName() +
                                ", Marks: " + found.getMarks()
                        );
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
