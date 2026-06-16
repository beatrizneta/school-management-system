package models;

public class Teacher {
    private int id;
    private String name;
    private String subject;

    public Teacher(int id, String name, String subject) {
        this.id = id;
        this.name = name;
        this.subject = subject;
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Professor: " + name);
        System.out.println("Disciplina: " + subject);
        System.out.println("---------------------------");
    }
}