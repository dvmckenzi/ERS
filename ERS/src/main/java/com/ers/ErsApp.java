package com.ers;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Base64;

import ch.qos.logback.classic.Logger;
import com.ers.controllers.ReimbursementController;
import com.ers.controllers.UserController;
import com.ers.utils.CreateReimbursementException;
import com.ers.utils.UserCreateException;
import com.ers.utils.UserLoginException;
import io.javalin.Javalin;
import io.javalin.http.NotFoundResponse;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.http.staticfiles.Location;
import org.slf4j.LoggerFactory;






public class ErsApp {

    private static final Logger logger = (Logger) LoggerFactory.getLogger(ErsApp.class);

    public static void main(String[] args) throws SQLException {

        ReimbursementController reimbursementC = new ReimbursementController();
        UserController uc = new UserController();
        //Assign javalin static file location
        Javalin app = Javalin.create(config -> {
            config.routes.before("/ers/*", ctx -> {

                if(ctx.path().equals("/ers/users") || ctx.sessionAttribute("username") != null) {
                    return;
                }
                uc.login(ctx);

                ctx.json("Authorized");
                ctx.status(200);

            });
            config.staticFiles.add("/public", Location.CLASSPATH);
            //On post request to endpoint /ers/login Call login method from Usercontroller
            config.routes.post("/login", ctx->{
                logger.info("Logging in");
                uc.login(ctx);
            });
            config.routes.get("/", ctx -> ctx.redirect("/index.html"));
            //On post request to endpoint /ers/users Call createUser method from Usercontroller
            config.routes.post("/ers/users", ctx->{
                logger.info("creating new user");
                uc.createUser(ctx);
            });
            //On post request to endpoint /ers/reimbursements Call createReimbursement method from ReimbursementController
            config.routes.post("/ers/reimbursements", reimbursementC::createReimbursement);
            //On put request to endpoint /ers/reimbursements Call editReimbursement method from ReimbursementController
            config.routes.put("/ers/reimbursements/{id}", reimbursementC::editReimbursement);
            //On put request to endpoint /ers/reimbursements/status/{id}/{status} Call approveDenyReimbursement method from ReimbursementController
            config.routes.put("/ers/reimbursements/{id}/{status}", reimbursementC::approveDenyReimbursement);
            //On get request to endpoint /ers/reimbursements Call viewAllReimbursements method from ReimbursementController
            config.routes.get("/ers/reimbursements", reimbursementC::viewAllReimbursements);
            //On get request to endpoint /ers/reimbursements Call viewMyReimbursements method from ReimbursementController
            config.routes.get("/ers/users/{id}/reimbursements", reimbursementC::viewMyReimbursements);


            //On thrown exception, return the exception message as html
            config.routes.exception(Exception.class, (e, ctx) -> {
                System.err.println("Internal Server Error: " + e.getMessage());
                logger.info(e.getMessage());
                ctx.status(500).result(e.getMessage());
            });
            config.routes.exception(UserCreateException.class, (e, ctx) -> {
                ctx.json(e.getMessage()).status(400);
            });
            config.routes.exception(NotFoundResponse.class, (e, ctx) -> {
                ctx.status(404).result(e.getMessage());
            });
            config.routes.exception(UserLoginException.class, (e, ctx) -> {
                ctx.status(401);
                ctx.json(e.getMessage());
            });
            config.routes.exception(CreateReimbursementException.class, (e, ctx) -> {
                ctx.status(400);
                ctx.json(e.getMessage());
            });
            //Get curent user and role
            config.routes.get("/currentuser", ctx -> {
                String username = ctx.sessionAttribute("username");
                String role = ctx.sessionAttribute("role");
                String id = ctx.sessionAttribute("id");

                logger.info(username+ "Current user test");
                Map<String,String> user = new HashMap<>();
                user.put("username",username);
                user.put("role",role);
                user.put("id",id);

                ctx.json(user);
            });
            config.routes.after("/logout",ctx->{
                logger.info("User " + ctx.sessionAttribute("username") + " logged out");
                ctx.redirect("/login.html");
                ctx.req().getSession().invalidate();
                ctx.result("You have been logged out");

            });
        });

        //Start javalin server on port 8080
        app.start(8080);

    }

}

