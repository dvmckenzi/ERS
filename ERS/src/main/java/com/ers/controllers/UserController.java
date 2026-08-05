package com.ers.controllers;

import com.ers.utils.postgresConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserController {
    //main--> controller-->service-->dao-->database
    public static void main(String[] args) throws SQLException {
        Connection con = postgresConn.getInstance().getConnection();

        PreparedStatement pst = con.prepareStatement("select * from users where username = ?");
        pst.setString(1, "admin");
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getString(1));
        }
        System.out.print("Program has ended");

    }
}
