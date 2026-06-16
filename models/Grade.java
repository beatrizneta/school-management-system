package models;

public class Grade {
    private String studentName;
    private String subject;
    private double grade1;
    private double grade2;

    public Grade(String studentName, String subject, double grade1, double grade2) {
        this.studentName = studentName;
        this.subject = subject;
        this.grade1 = grade1;
        this.grade2 = grade2;
    }

    public double getAverage() {
        return (grade1 + grade2) / 2;
    }

    public void displayGrade() {
        System.out.println("Aluno: " + studentName);
        System.out.println("Disciplina: " + subject);
        System.out.println("Nota 1: " + grade1);
        System.out.println("Nota 2: " + grade2);
        System.out.println("Média: " + getAverage());
        System.out.println("Situação: " + (getAverage() >= 7 ? "Aprovado" : "Recuperação"));
        System.out.println("---------------------------");
    }
}