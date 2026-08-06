package com.ers;

import java.sql.SQLException;

import com.ers.controllers.UserController;
import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

public class ErsApp {
    public static void main(String[] args) throws SQLException {

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/", Location.CLASSPATH);
        });
        app.post("/ers/login", UserController::login);
        app.post("/ers/users", UserController::createUser);
        app.start(8080);





    }
}
