package com.ers.service;

import com.ers.dao.UserDAOImpl;
import com.ers.model.User;
import com.ers.utils.postgresConn;

import java.sql.Connection;
import java.sql.SQLException;

public class UserServiceImp implements UserService{

    public static UserDAOImpl userDAO = new UserDAOImpl();

    //Checks for valid data entry. Throws custom exception on invalid data according to constraints
    @Override
    public void createUser(User user) throws SQLException {

        //Error constraint checks
        if(user==null) {
            throw new IllegalArgumentException("User is empty");
        }
        else if(user.getFirstName().trim().isEmpty() || user.getLastName().trim().isEmpty())
        {
            throw new IllegalArgumentException("First name or last name is empty");
        }else if(user.getUsername().trim().isEmpty())
        {
            throw new IllegalArgumentException("Username is empty");
        }else if(user.getPassword().trim().isBlank())
        {
            throw new IllegalArgumentException("Password is empty");
        }else if (user.getDepartment() <= 0)
        {
            throw new IllegalArgumentException("Department id is invalid");
        }else {
            userDAO.createUser(user);
        }

    }

    @Override
    public void login(String username, String password) {

    }

    @Override
    public void logout() {

    }
}
