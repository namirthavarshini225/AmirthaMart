package com.amirtha.amirthamart.controller;
import com.amirtha.amirthamart.model.User;
import com.amirtha.amirthamart.service.UserService;
import java.sql.SQLException;
public class UserController {
    private UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }
    public User login(String email, String password) throws SQLException {
        return userService.login(email, password);
    }
    public boolean register(User user) throws SQLException {
        return userService.register(user);
    }
}