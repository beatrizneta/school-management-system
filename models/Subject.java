package models;

public class Subject {
    private int id;
    private String name;
    private int workload;

    public Subject(int id, String name, int workload) {
        this.id = id;
        this.name = name;
        this.workload = workload;
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Disciplina: " + name);
        System.out.println("Carga horária: " + workload + "h");
        System.out.println("---------------------------");
    }
}