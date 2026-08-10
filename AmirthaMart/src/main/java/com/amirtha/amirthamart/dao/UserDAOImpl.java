package com.amirtha.amirthamart.dao;
import com.amirtha.amirthamart.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class UserDAOImpl implements UserDAO {
    private Connection connection;
     public UserDAOImpl(Connection connection) {
        this.connection = connection;
    }
     
    @Override
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            var result = statement.executeQuery();
            if (result.next()) {
                return new User(
                    result.getInt("user_id"),
                    result.getString("name"),
                    result.getString("email"),
                    result.getString("password"),
                    result.getString("role")
                );
            }
        }
       return null;
    }

    @Override
public boolean save(User user) throws SQLException {
    String sql = "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";
    try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setString(1, user.getName());
        statement.setString(2, user.getEmail());
        statement.setString(3, user.getPassword());
        statement.setString(4, user.getRole());
          return statement.executeUpdate() > 0;
    }
}
}