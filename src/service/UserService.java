package service;

import dao.UserDAO;
import model.User;

public class UserService {
    private final UserDAO userDAO = new UserDAO();

    public boolean register(String name, String email, String password) {
        if (name == null || name.isEmpty() || email == null || email.isEmpty() || password == null || password.isEmpty()) {
            System.out.println("All fields are required.");
            return false;
        }
        User user = new User(name, email, password);
        return userDAO.register(user);
    }

    public User login(String email, String password) {
        if (email == null || password == null) {
            System.out.println("Email and password are required.");
            return null;
        }
        return userDAO.login(email, password);
    }
}
