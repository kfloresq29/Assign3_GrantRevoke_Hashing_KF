package com.assign3.dao;

import java.sql.*;
import com.assign3.model.RegisterForm;

/**
 * RegisterDao - Data Access Object/ (CRUD)
 */
public class RegisterDao {

    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/assignment3_kf?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DB_USER = "nets1038_w2026_kf";
    private static final String DB_PASS = "password123";

    /**
     * Get database connection
     */
    private Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    // =================
    // CRUD OPERATIONS 
    // =================

    /**
     * CREATE - Insert new user into database
      */
    public boolean insertUser(RegisterForm form) throws SQLException, ClassNotFoundException {
        
        String sql = "INSERT INTO student_registration (username, password_hash, mobile, email) VALUES (?, ?, ?, ?)";
        
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, form.getUsername());
            ps.setString(2, form.getPassword()); // Already hashed in servlet
            ps.setString(3, form.getMobile());
            ps.setString(4, form.getEmail());
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        }
    }

    /**
     * READ - Select user from database by username
      */
    public RegisterForm selectUserByUsername(String username) throws SQLException, ClassNotFoundException {
        
        String sql = "SELECT id, username, password_hash, mobile, email FROM student_registration WHERE username = ?";
        
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, username);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    RegisterForm form = new RegisterForm();
                    form.setId(rs.getInt("id"));
                    form.setUsername(rs.getString("username"));
                    form.setPassword(rs.getString("password_hash"));
                    form.setMobile(rs.getString("mobile"));
                    form.setEmail(rs.getString("email"));
                    return form;
                }
            }
        }
        return null;
    }

    /**
     * READ - Select all users from database
          */
    public ResultSet selectAllUsers() throws SQLException, ClassNotFoundException {
        
        String sql = "SELECT id, username, mobile, email, password_hash FROM student_registration ORDER BY id DESC";
        
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        
        return ps.executeQuery();
        
    }

    /**
     * UPDATE - Update user mobile and email
     * @param id User ID
     * @param mobile New mobile number
     * @param email New email
     * @return true if update successful, false otherwise
     */
    public boolean updateUser(int id, String mobile, String email) throws SQLException, ClassNotFoundException {
        
        String sql = "UPDATE student_registration SET mobile = ?, email = ? WHERE id = ?";
        
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, mobile);
            ps.setString(2, email);
            ps.setInt(3, id);
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        }
    }

    /**
     * DELETE - Delete user from database
     * @param id User ID to delete
     * @return true if delete successful, false otherwise
     */
    public boolean deleteUser(int id) throws SQLException, ClassNotFoundException {
        
        String sql = "DELETE FROM student_registration WHERE id = ?";
        
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        }
    }

    /**
     * Check if username already exists
     * @param username Username to check
     * @return true if exists, false otherwise
     */
    public boolean usernameExists(String username) throws SQLException, ClassNotFoundException {
        
        String sql = "SELECT COUNT(*) FROM student_registration WHERE username = ?";
        
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, username);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
}
