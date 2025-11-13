package org.example.service;

import org.example.dao.UserDAO;
import org.example.model.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class UserService {
    private UserDAO userDAO = new UserDAO();
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public void register(String name, String email, String password) {
        String hashedPassword = encoder.encode(password);  // Encrypt password
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(hashedPassword);

        boolean success = userDAO.register(user);
        if (success) {
            System.out.println(" User registered successfully!");
        } else {
            System.out.println(" Registration failed.");
        }
    }

    public User login(String email, String password) {
        User user = userDAO.findByEmail(email);
        if (user != null && encoder.matches(password, user.getPassword())) {
            System.out.println(" Login successful!");
            return user;
        } else {
            System.out.println(" Invalid email or password!");
            return null;
        }
    }
}
