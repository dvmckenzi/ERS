package com.ers.controllers;

import com.ers.model.User;
import com.ers.service.UserServiceImp;
import com.ers.utils.PasswordUtil;
import io.javalin.http.Context;

import java.sql.SQLException;

public class UserController {
    //main--> controller-->service-->dao-->database
    public static UserServiceImp usrservice = new UserServiceImp();

    public static void login(Context ctx) throws Exception {

        User user = ctx.bodyAsClass(User.class);
        if (usrservice.login(user.getUsername(), user.getPassword())) {
            ctx.json("{\"message\":\"user logged in successfully\"}");
            ctx.status(200);
        } else {
            ctx.json("{\"message\":\"Invalid username or password\"}").status(401);
        }
    }
    //Receives context object from javalin and builds a User object from body of context object.
    // Then sends object to create user service layer for constraint checks
    public static void createUser(Context ctx) throws Exception {

        User user = ctx.bodyAsClass(User.class);
        usrservice.createUser(user);
        ctx.json(user).status(201);

    }

}
