package com.assign3.model;

/**
 * RegisterForm*/
public class RegisterForm {
    
    // Private fields
    private int id;
    private String username;
    private String password;
    private String mobile;
    private String email;

    /**
     * Default constructor
     */
    public RegisterForm() {
        // Default constructor
    }

    /**
     * Constructor with all fields
     */
    public RegisterForm(String username, String password, String mobile, String email) {
        this.username = username;
        this.password = password;
        this.mobile = mobile;
        this.email = email;
    }

    /**
     * Constructor with ID (for database retrieval)
     */
    public RegisterForm(int id, String username, String password, String mobile, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.mobile = mobile;
        this.email = email;
    }

    // Getters and Setters
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * toString method for debugging
     */
    @Override
    public String toString() {
        return "RegisterForm [id=" + id + ", username=" + username + 
               ", mobile=" + mobile + ", email=" + email + "]";
    }
}
