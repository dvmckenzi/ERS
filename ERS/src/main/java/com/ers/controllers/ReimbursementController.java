package com.ers.controllers;

import com.ers.model.User;
import com.ers.model.UserRole;
import io.javalin.http.Context;
import com.ers.model.Reimbursement;
import com.ers.service.ReimbursementServiceImp;


import java.util.List;

public class ReimbursementController {
    private final ReimbursementServiceImp service;

    public ReimbursementController(){
        service = new ReimbursementServiceImp();
    }

    public void createReimbursement(Context ctx) {
        Reimbursement reimbursement = ctx.bodyAsClass(Reimbursement.class);

        //Gets user session attribute
        String user = ctx.sessionAttribute("username");
        reimbursement.setAuthor(user);

        service.create(reimbursement);
        ctx.status(201);
    }
    public void editReimbursement(Context ctx) {
        Reimbursement reimbursement = ctx.bodyAsClass(Reimbursement.class);

        String user = ctx.sessionAttribute("username");
        reimbursement.setAuthor(user);

        int id= Integer.parseInt(ctx.pathParam("id"));
        reimbursement.setID(id);

        service.edit(reimbursement);
        ctx.status(200);
    }
    public void approveDenyReimbursement(Context ctx) {
        Reimbursement reimbursement = ctx.bodyAsClass(Reimbursement.class);

        String user = ctx.sessionAttribute("username");

        reimbursement.setResolver(user);

        int id= Integer.parseInt(ctx.pathParam("id"));
        reimbursement.setID(id);

        String status = ctx.pathParam("status");

        service.approveDenyReimbursement(reimbursement, status);
        ctx.status(200);
    }
    public void viewMyReimbursements(Context ctx) {
        String user = ctx.sessionAttribute("username");
        List<Reimbursement> reimbursements =service.view(user);
        ctx.json(reimbursements);
        ctx.status(200);
    }
    public void viewAllReimbursements(Context ctx) {
        List<Reimbursement> reimbursements = service.viewAll();
        ctx.json(reimbursements);
        ctx.status(200);
    }
}
