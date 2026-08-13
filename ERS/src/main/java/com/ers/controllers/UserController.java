package com.ers.controllers;

import com.ers.ErsApp;
import com.ers.model.User;
import com.ers.service.UserServiceImp;
import com.ers.utils.PasswordUtil;
import io.javalin.http.Context;
import io.javalin.http.UnauthorizedResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;


public class UserController {
    //main--> controller-->service-->dao-->database
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    public static UserServiceImp usrservice = new UserServiceImp();

    public void login(Context ctx) throws Exception {

        User user = ctx.bodyAsClass(User.class);
        if (usrservice.login(user.getUsername(), user.getPassword(),user)) {
            ctx.sessionAttribute("username", user.getUsername());
            ctx.sessionAttribute("role", user.getRole().toString());
            ctx.status(200);
            logger.info("User: " + user.getUsername() + " Role: " + user.getRole().toString() + " Logged in successfully");
        } else {
            logger.info("Failed login for user: " + user.getUsername());
            ctx.status(401);
            throw new UnauthorizedResponse("Incorrect Username or Password");

        }
    }
    //Receives context object from javalin and builds a User object from body of context object.
    // Then sends object to create user service layer for constraint checks
    public void createUser(Context ctx) throws Exception {

        User user = ctx.bodyAsClass(User.class);
        logger.info("creating new user");
        usrservice.createUser(user);
        ctx.json(user).status(201);

    }

}
