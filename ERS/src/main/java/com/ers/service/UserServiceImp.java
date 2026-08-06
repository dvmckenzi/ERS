package com.ers.service;

import com.ers.dao.UserDAOImp;
import com.ers.model.User;

import java.sql.SQLException;

public class UserServiceImp{

    public static UserDAOImp userDAO = new UserDAOImp();

    //Checks for valid data entry. Throws custom exception on invalid data according to constraints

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
        }else if (user.getDepartment().trim().isEmpty())
        {
            throw new IllegalArgumentException("Department is empty");
        }else {
            userDAO.createUser(user);
        }

    }

    public void login(String username, String password) {

    }


    public void logout() {

    }
}
