package services;

import java.util.ArrayList;
import java.util.List;

import enums.UserRole;
import models.User;

public class AuthService {
    private List<User> users = new ArrayList<>();

    public AuthService() {
        users.add(new User("Administrador", "admin@school.com", "1234", UserRole.ADMIN));
        users.add(new User("Professor", "professor@school.com", "1234", UserRole.TEACHER));
        users.add(new User("Aluno", "aluno@school.com", "1234", UserRole.STUDENT));
    }

    public User login(String email, String password) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email) && user.checkPassword(password)) {
                return user;
            }
        }
        return null;
    }
}