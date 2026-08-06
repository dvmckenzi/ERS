package com.ers.dao;

import com.ers.model.User;

import java.sql.SQLException;

public interface UserDAO {
    public void createUser(User user) throws SQLException;

}
