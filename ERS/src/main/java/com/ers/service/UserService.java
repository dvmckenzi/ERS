package com.ers.service;

import com.ers.model.User;

import java.sql.SQLException;

public interface UserService {
    public void createUser(User user) throws SQLException;
    public void login(String username, String password);
    public void logout();
}
