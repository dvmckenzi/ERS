package com.ers.dao;

import com.ers.model.User;
import com.ers.utils.postgresConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserDAOImpl implements UserDAO {

    @Override
    public void createUser(User user) {

        //Attempt connection to database and execute query to insert New User into database.(post constraint checks)
       try( Connection con = postgresConn.getInstance().getConnection())
        {
            String sql = "INSERT INTO users (username, pwd,first_name, last_name, department_id,userrole) VALUES (?, ?, ?, ?, ?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getFirstName());
            ps.setString(4, user.getLastName());
            ps.setInt(5, user.getDepartment());
            ps.setString(6, user.getRole());
            ps.executeUpdate();


        }catch(SQLException e){
           throw new RuntimeException(e);
        }
    }
}
