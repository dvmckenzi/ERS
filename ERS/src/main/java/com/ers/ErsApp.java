package com.ers;

import java.sql.SQLException;


import com.ers.controllers.ReimbursementController;
import com.ers.controllers.UserController;
import io.javalin.Javalin;
import io.javalin.http.NotFoundResponse;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.http.staticfiles.Location;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class ErsApp {

    private static final Logger logger = LoggerFactory.getLogger(ErsApp.class);

    public static void main(String[] args) throws SQLException {

        ReimbursementController reimbursementC = new ReimbursementController();
        UserController uc = new UserController();
        //Assign javalin static file location
        Javalin app = Javalin.create(config -> {
//            config.routes.before("/ers/*",ctx -> {
//                if(!ctx.path().startsWith("/ers/*")) {
//                    return;
//                }
//                if (ctx.sessionAttribute("currentUser") == null)
//                {
//                    //throw new UnauthorizedResponse("Missing Credentials");
//                    ctx.sessionAttribute("loginRedirect", ctx.path());
//                    ctx.redirect("/index.html");
//                }
//
//            });
            config.staticFiles.add("/public", Location.CLASSPATH);
            //On post request to endpoint /ers/login Call login method from Usercontroller
            config.routes.post("/login", ctx->{
                logger.info("Logging in");
                uc.login(ctx);
            });
            //On post request to endpoint /ers/users Call createUser method from Usercontroller
            config.routes.post("/ers/users", ctx->{
                logger.info("creating new user");
                uc.createUser(ctx);
            });
            //On post request to endpoint /ers/reimbursements Call createReimbursement method from ReimbursementController
            config.routes.post("/ers/reimbursements", reimbursementC::createReimbursement);
            //On thrown exception, return the exception message as html
            config.routes.exception(Exception.class, (e, ctx) -> {
                System.err.println("Internal Server Error: " + e.getMessage());
                e.printStackTrace();
                ctx.status(500);

                ctx.json("\"" + e.getMessage() + "\"");
            });
            config.routes.exception(NotFoundResponse.class, (e, ctx) -> {
                ctx.status(404);
                ctx.json("\""+ e.getMessage()+"\"");
            });
            config.routes.exception(UnauthorizedResponse.class, (e, ctx) -> {
                ctx.status(401);
                ctx.json("\""+ e.getMessage()+"\"");
            });


            config.routes.after("/logout",ctx->{
                logger.info("User logged out");
                ctx.req().getSession().invalidate();
            });
        });


        //Start javalin server on port 8080
        app.start(8080);

    }
}
