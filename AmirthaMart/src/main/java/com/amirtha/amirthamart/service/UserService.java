package com.amirtha.amirthamart.service;
import com.amirtha.amirthamart.dao.UserDAO;
import com.amirtha.amirthamart.model.User;
import java.sql.SQLException;
public class UserService {
    private UserDAO userDAO;
    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }
    public User login(String email, String password) throws SQLException {
        User user = userDAO.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
         return null;
    }
public boolean register(User user) throws SQLException {
        if (userDAO.findByEmail(user.getEmail()) != null) {
            return false;
        }
        return userDAO.save(user);
    }
}
