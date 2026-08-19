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
import java.util.Base64;


public class UserController{
    //main--> controller-->service-->dao-->database
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    public static UserServiceImp usrservice = new UserServiceImp();

    public void login(Context ctx) throws Exception {
        User user;
        String pwd;
        String auth = ctx.header("Authorization");
        logger.info("Auth Header: " + auth);
        if (auth == null) {
            throw new UnauthorizedResponse("No authorization header found");
        }
        if(auth.startsWith("Basic ")) {
            pwd = auth.substring(6).trim();
        }else {
            pwd = auth;
        }

        logger.info("Pwd: " + pwd);

        if(ctx.body().isEmpty() ) {
            user = new User();
        }else {
            user = ctx.bodyAsClass(User.class);
        }
        logger.info("User: " + user.getUsername());
        usrservice.login(user.getUsername(), pwd,user);
        ctx.sessionAttribute("username", user.getUsername());
        ctx.sessionAttribute("role", user.getRole().toString());
        ctx.sessionAttribute("userID",user.getID());
        ctx.status(200);
        logger.info("User: " + user.getUsername() + " Role: " + user.getRole().toString() + " Logged in successfully");
    }
    //Receives context object from javalin and builds a User object from body of context object.
    // Then sends object to create user service layer for constraint checks
    public void createUser(Context ctx) throws Exception {

        User user = ctx.bodyAsClass(User.class);
        usrservice.createUser(user);
        ctx.json(user).status(201);

    }

}
