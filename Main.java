import java.util.Scanner;

import enums.UserRole;
import models.Student;
import models.User;
import services.AuthService;
import services.DashboardService;
import services.StudentService;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        AuthService authService = new AuthService();
        StudentService studentService = new StudentService();
        DashboardService dashboardService = new DashboardService(studentService);

        System.out.println("===== SCHOOL MANAGEMENT SYSTEM =====");

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Senha: ");
        String password = scanner.nextLine();

        User loggedUser = authService.login(email, password);

        if (loggedUser == null) {
            System.out.println("Login inválido.");
            scanner.close();
            return;
        }

        System.out.println("Bem-vindo(a), " + loggedUser.getName());
        System.out.println("Perfil: " + loggedUser.getRole());

        int option;

        do {
            System.out.println("\n===== MENU =====");

            if (loggedUser.getRole() == UserRole.ADMIN) {
                System.out.println("1 - Cadastrar aluno");
                System.out.println("2 - Listar alunos");
                System.out.println("3 - Ver dashboard");
                System.out.println("0 - Sair");
            } else if (loggedUser.getRole() == UserRole.TEACHER) {
                System.out.println("1 - Listar alunos");
                System.out.println("0 - Sair");
            } else {
                System.out.println("1 - Ver informações do aluno");
                System.out.println("0 - Sair");
            }

            System.out.print("Escolha uma opção: ");
            option = scanner.nextInt();
            scanner.nextLine();

            if (loggedUser.getRole() == UserRole.ADMIN) {
                switch (option) {
                    case 1:
                        System.out.print("Nome do aluno: ");
                        String name = scanner.nextLine();

                        System.out.print("Idade: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Turma: ");
                        String className = scanner.nextLine();

                        System.out.print("Mensalidade: ");
                        double monthlyFee = scanner.nextDouble();

                        System.out.print("Pagamento em dia? true/false: ");
                        boolean paymentStatus = scanner.nextBoolean();

                        Student student = new Student(
                                studentService.getTotalStudents() + 1,
                                name,
                                age,
                                className,
                                monthlyFee,
                                paymentStatus
                        );

                        studentService.addStudent(student);
                        break;

                    case 2:
                        studentService.listStudents();
                        break;

                    case 3:
                        dashboardService.showDashboard();
                        break;

                    case 0:
                        System.out.println("Encerrando sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }
            } else if (loggedUser.getRole() == UserRole.TEACHER) {
                if (option == 1) {
                    studentService.listStudents();
                }
            } else {
                if (option == 1) {
                    System.out.println("Área do aluno em desenvolvimento.");
                }
            }

        } while (option != 0);

        scanner.close();
    }
}