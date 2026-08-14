package com.ers.model;

public class Reimbursement {
    private int id;
    private String description;
    private double amount;
    private ReimbursementStatus status;
    private ReimbursementType type;
    private String author;
    private String resolver;
    private String department;


    public Reimbursement(){}

    public Reimbursement(int id, String description, double amount, ReimbursementStatus status, ReimbursementType type, String author, String resolver) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.status = status;
        this.type = type;
        this.author = author;
        this.resolver = resolver;
    }

    public int getID(){return id;}
    public void setID(int id){
        this.id = id;
    }

    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description = description;
    }

    public double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount = amount;
    }

    public ReimbursementStatus getStatus(){
        return this.status;
    }
    public void setStatus(ReimbursementStatus status){
        this.status = status;
    }

    public ReimbursementType getType() {
        return this.type;
    }

    public void setType(ReimbursementType type) {
        this.type = type;
    }

    public String getAuthor() {
        return this.author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getResolver() {
        return this.resolver;
    }

    public void setResolver(String resolver) {
        this.resolver = resolver;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}

