package com.sms.service;

import java.util.ArrayList;
import com.sms.model.Student;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void removeStudent(int roll) {
        students.removeIf(st -> st.getRoll() == roll);
    }

    public Student searchStudent(int roll) {
        for(Student s : students) {
            if(s.getRoll() == roll) 
                return s;
        }
        return null;
    }

    public double calculateAverage() {
        if(students.isEmpty())
             return 0;

        double total = 0;
        for(Student s : students) {
            total += s.getMarks();
        }
        return total / students.size();
    }

    public void showAll() {
        for(Student s : students) {
            System.out.println("Roll: " + s.getRoll() + ", Name: " + s.getName() +
                               ", Marks: " + s.getMarks());
        }
    }
}