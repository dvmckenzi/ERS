package com.ers.service;

import com.ers.model.User;

public interface UserService {
    public void createUser(User user);
    public void login(String username, String password);
    public void logout();
}
