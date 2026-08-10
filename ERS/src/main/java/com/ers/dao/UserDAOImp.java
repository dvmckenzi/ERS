package com.ers.dao;

import com.ers.model.User;
import com.ers.utils.postgresConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAOImp {


    public void createUser(User user) {

        //Attempt connection to database and execute query to insert New User into database.(post constraint checks)
       try( Connection con = postgresConn.getInstance().getConnection())
        {
            int deptID =0;

            String sql = "SELECT id FROM department where name = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getDepartment());
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                deptID = rs.getInt("id");
            }else {
                throw new Exception("Department" + user.getDepartment()+" not found");
            }

            sql = "INSERT INTO users (username, pwd,first_name, last_name, department_id,userrole) VALUES (?, ?, ?, ?, ?,?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getFirstName());
            ps.setString(4, user.getLastName());
            ps.setInt(5, deptID);
            ps.setString(6, user.getRole().name());
            ps.executeUpdate();


        }catch(SQLException e){
           throw new RuntimeException(e);
        } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }
    public String getHashedPwd(String username) {
        // Implement login logic here
        //Attempt connection to database and execute query to insert New User into database.(post constraint checks)
        try( Connection con = postgresConn.getInstance().getConnection())
        {
            String sql = "SELECT pwd FROM users where username = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return rs.getString("pwd");
            }else {
                throw new Exception("username not found");
            }

        }catch(SQLException e){
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
