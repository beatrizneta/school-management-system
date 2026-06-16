package services;

import java.util.ArrayList;
import java.util.List;

import models.Student;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Aluno cadastrado com sucesso!");
    }

    public void listStudents() {
        if (students.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (Student student : students) {
            student.displayInfo();
        }
    }

    public int getTotalStudents() {
        return students.size();
    }

    public double getTotalRevenue() {
        double total = 0;

        for (Student student : students) {
            if (student.isPaymentStatus()) {
                total += student.getMonthlyFee();
            }
        }

        return total;
    }
}