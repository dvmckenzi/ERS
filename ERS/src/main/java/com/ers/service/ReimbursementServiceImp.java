package com.ers.service;

import com.ers.dao.ReimbursementDAOImp;
import com.ers.model.Reimbursement;
import com.ers.model.ReimbursementStatus;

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
    public void approveDenyReimbursement(Reimbursement reimbursement, String status) {
        if(reimbursement.getStatus() != ReimbursementStatus.PENDING) {
            throw new IllegalArgumentException("Status must be PENDING");
        }
        if (!status.equals(ReimbursementStatus.APPROVED.name()) &&
                !status.equals(ReimbursementStatus.DENIED.name())) {
            throw new IllegalArgumentException(
                    "Status must be APPROVED or DENIED"
            );
        }

        reimbursement.setStatus(ReimbursementStatus.valueOf(status));
        dao.approveDeny(reimbursement);
    }
    public List<Reimbursement> view(String username) {
        return dao.view(username);
    }
    public List<Reimbursement> viewAll() {
        return dao.viewAll();
    }
}
