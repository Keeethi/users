package com.tap.model;

import java.sql.Timestamp;

public class user {

    private int userid;
    private String username;
    private String password;
    private String email;
    private String address;
    private String role;
    private Timestamp createDate;
    private Timestamp lastLoginDate;

    // Default Constructor
    public user() {

    }

    // Constructor for insert
    public user(String username, String password, String email,
                String address, String role) {

        this.username = username;
        this.password = password;
        this.email = email;
        this.address = address;
        this.role = role;
    }

    // Constructor for fetch data
    public user(int userid, String username, String password,
                String email, String address, String role,
                Timestamp createDate, Timestamp lastLoginDate) {

        this.userid = userid;
        this.username = username;
        this.password = password;
        this.email = email;
        this.address = address;
        this.role = role;
        this.createDate = createDate;
        this.lastLoginDate = lastLoginDate;
    }

    // Getters and Setters

    public int getUserId() {
        return userid;
    }

    public void setUserId(int userid) {
        this.userid = userid;
    }

    public String getUserName() {
        return username;
    }

    public void setUserName(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Timestamp getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Timestamp createDate) {
        this.createDate = createDate;
    }

    public Timestamp getLastLoginDate() {
        return lastLoginDate;
    }

    public void setLastLoginDate(Timestamp lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }

@Override
public String toString() {
    return "user [userid=" + userid +
            ", username=" + username +
            ", password=" + password +
            ", email=" + email +
            ", address=" + address +
            ", role=" + role +
            ", createDate=" + createDate +
            ", lastLoginDate=" + lastLoginDate + "]";
}
}