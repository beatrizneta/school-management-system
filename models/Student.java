package models;

public class Student {
    private int id;
    private String name;
    private int age;
    private String className;
    private double monthlyFee;
    private boolean paymentStatus;

    public Student(int id, String name, int age, String className, double monthlyFee, boolean paymentStatus) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.className = className;
        this.monthlyFee = monthlyFee;
        this.paymentStatus = paymentStatus;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getClassName() {
        return className;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public boolean isPaymentStatus() {
        return paymentStatus;
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Aluno: " + name);
        System.out.println("Idade: " + age);
        System.out.println("Turma: " + className);
        System.out.println("Mensalidade: R$ " + monthlyFee);
        System.out.println("Pagamento: " + (paymentStatus ? "Em dia" : "Pendente"));
        System.out.println("---------------------------");
    }
}