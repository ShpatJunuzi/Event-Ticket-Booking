package org.example.eventbookingticket.model;

public class User {
    private int userId;
    private String username;
    private String password;
    private int roleId;


    public User(int userId, String username, String password, int roleId) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.roleId = roleId;
    }


    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getRoleId() { return roleId; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
}