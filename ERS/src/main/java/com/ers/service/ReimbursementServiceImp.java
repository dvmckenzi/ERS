package com.ers.service;

import com.ers.dao.ReimbursementDAOImp;
import com.ers.model.Reimbursement;
import com.ers.model.ReimbursementStatus;
import com.ers.model.User;

import java.util.List;

public class ReimbursementServiceImp {
    private final ReimbursementDAOImp dao;

    public ReimbursementServiceImp(){
        dao = new ReimbursementDAOImp();
    }

    public void create(Reimbursement reimbursement) {

        if (reimbursement.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be a positive value");
        }
        dao.create(reimbursement);
    }
    public void edit(Reimbursement reimbursement) {
        //edit reimbursement fields while status still pending
        if(reimbursement.getStatus() == ReimbursementStatus.APPROVED || reimbursement.getStatus() == ReimbursementStatus.DENIED) {
            throw new IllegalArgumentException("Status must be PENDING");
        }
        dao.edit(reimbursement);
    }
    public void approve(Reimbursement reimbursement, User user) {
        //If role is manager then approve reimbursement and change status to approved
        if(!user.getRole().equals("MANAGER")){
            throw new IllegalArgumentException("Only MANAGER roles can approve this service");
        }
        if(reimbursement.getStatus() != ReimbursementStatus.PENDING) {
            throw new IllegalArgumentException("Status must be PENDING");
        }
        reimbursement.setStatus(ReimbursementStatus.APPROVED);
        dao.approve(reimbursement);
    }
    public void deny(Reimbursement reimbursement, User user) {
        //If role is manager then deny reimbursement and change status to denied
        if(!user.getRole().equals("MANAGER")){
            throw new IllegalArgumentException("Only MANAGER roles can deny this service");
        }
        if(reimbursement.getStatus() != ReimbursementStatus.PENDING) {
            throw new IllegalArgumentException("Status must be PENDING");
        }
        reimbursement.setStatus(ReimbursementStatus.DENIED);
        dao.deny(reimbursement);
    }
    public List<Reimbursement> view(int authorID) {
        return dao.view(authorID);
    }
    public List<Reimbursement> viewAll() {
        return dao.viewAll();
    }
}
