package com.ers.controllers;

import com.ers.model.User;
import com.ers.service.UserService;
import com.ers.service.UserServiceImp;
import com.ers.utils.postgresConn;
import io.javalin.http.Context;

import java.lang.reflect.Type;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserController {
    //main--> controller-->service-->dao-->database
    public static UserServiceImp usrservice = new UserServiceImp();

    public static void login(Context ctx)
    {

    }
    //Receives context object from javalin and builds a User object from body of context object.
    // Then sends object to create user service layer for constraint checks
    public static void createUser(Context ctx) throws SQLException {
        User user = ctx.bodyAsClass(User.class);
        usrservice.createUser(user);
        //ctx.json(ctx.formParam("Role"));
        ctx.json(user).status(200);
    }

}
