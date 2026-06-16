package services;

public class DashboardService {
    private StudentService studentService;

    public DashboardService(StudentService studentService) {
        this.studentService = studentService;
    }

    public void showDashboard() {
        System.out.println("===== DASHBOARD ESCOLAR =====");
        System.out.println("Total de alunos: " + studentService.getTotalStudents());
        System.out.println("Receita mensal recebida: R$ " + studentService.getTotalRevenue());
        System.out.println("=============================");
    }
}