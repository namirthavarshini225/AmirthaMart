package com.amirtha.amirthamart.dao;
import com.amirtha.amirthamart.model.User;
import java.sql.SQLException;
public interface UserDAO {
    User findByEmail(String email) throws SQLException;
    boolean save(User user) throws SQLException;
}
