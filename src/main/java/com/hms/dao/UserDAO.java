package com.hms.dao;

import com.hms.model.User;
import com.hms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    /**
     * Validate user login
     * @param username User's username
     * @param password User's password
     * @return User object if valid, otherwise null
     */
    public static User validateUser(String username, String password) {
        User user = null;
        String sql = "SELECT user_id, username, role FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    user = new User();
                    user.setUserId(rs.getInt("user_id"));
                    user.setUsername(rs.getString("username"));
                    user.setRole(rs.getString("role"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }

    /**
     * Get all users with role 'PATIENT'
     * @return List of patient users
     */
    public static List<User> getAllPatientUsers() {
        return getUsersByRole("PATIENT");
    }

    /**
     * Get all users with role 'DOCTOR'
     * @return List of doctor users
     */
    public static List<User> getAllDoctorUsers() {
        return getUsersByRole("DOCTOR");
    }

    /**
     * Helper method to get all active users by role
     * @param role Role of the users (PATIENT or DOCTOR)
     * @return List of users with the given role
     */
    private static List<User> getUsersByRole(String role) {
        List<User> users = new ArrayList<>();
        String sql = "SELECT user_id, username FROM users WHERE role=? AND status='ACTIVE'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, role);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    User u = new User();
                    u.setUserId(rs.getInt("user_id"));
                    u.setUsername(rs.getString("username"));
                    users.add(u);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }

}
