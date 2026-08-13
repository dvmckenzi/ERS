package com.ers.dao;

import com.ers.controllers.UserController;
import com.ers.model.User;
import com.ers.model.UserRole;
import com.ers.utils.postgresConn;
import io.javalin.http.NotFoundResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAOImp {
    private static final Logger logger = LoggerFactory.getLogger(UserDAOImp.class);

    public void createUser(User user) {

        //Attempt connection to database and execute query to insert New User into database.(post constraint checks)
       try( Connection con = postgresConn.getInstance().getConnection())
        {

            int deptID =0;
            //Finds department ID based on department name
            String sql = "SELECT id FROM department where name = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getDepartment());
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                deptID = rs.getInt("id");
            }else {
                logger.info("Department" + user.getDepartment()+" not found");
                throw new NotFoundResponse("Department" + user.getDepartment()+" not found");
            }

            //Checks if username already exists
            sql ="SELECT username FROM users where username = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            rs = ps.executeQuery();

            if(rs.next()){
                throw new SQLException("Username already exists");
            }

            //Inserts data and makes a record for new user
            sql = "INSERT INTO users (username, pwd,first_name, last_name, department_id,userrole) VALUES (?, ?, ?, ?, ?,?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getFirstName());
            ps.setString(4, user.getLastName());
            ps.setInt(5, deptID);
            ps.setString(6, user.getRole().name());
            ps.executeUpdate();
            logger.info("user has been created");

        } catch (Exception e) {
           logger.error(e.getMessage());
           throw new RuntimeException(e);
       }
    }
    public String getHashedPwd(String username, User user) {
        // Implement login logic here
        //Attempt connection to database and execute query to insert New User into database.(post constraint checks)
        try( Connection con = postgresConn.getInstance().getConnection())
        {
            String sql = "SELECT pwd,userrole FROM users where username = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                user.setRole(UserRole.valueOf(rs.getString("userrole").toUpperCase()));
                return rs.getString("pwd");
            }else {
                throw new NotFoundResponse("User not found");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
