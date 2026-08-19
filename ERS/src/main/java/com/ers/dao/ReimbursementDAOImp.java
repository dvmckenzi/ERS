package com.ers.dao;

import com.ers.controllers.UserController;
import com.ers.model.*;
import com.ers.utils.postgresConn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReimbursementDAOImp {
    private static final Logger logger = LoggerFactory.getLogger(ReimbursementDAOImp.class);
    public void create(Reimbursement reimbursement) {

        int userID =0;

        String sql = "SELECT id FROM users where username = ?";
        String sql2 = "INSERT INTO reimbursement (rmb_description, amount, rmb_type, author_id,resolver_id) VALUES (?,?,?,?,?)";

        try (Connection con = postgresConn.getInstance().getConnection())
        {
            try (PreparedStatement ps = con.prepareStatement(sql); PreparedStatement ps2 = con.prepareStatement(sql2);){
                ps.setString(1, reimbursement.getAuthor());

                try (ResultSet rs = ps.executeQuery();){
                    if(rs.next()){
                        userID = rs.getInt("id");
                    }else {
                        throw new SQLException("User " + reimbursement.getAuthor()+" not found");
                    }
                }catch (SQLException e){
                    throw new RuntimeException(e);
                }

                ps2.setString(1, reimbursement.getDescription());
                ps2.setDouble(2, reimbursement.getAmount());
                ps2.setString(3, reimbursement.getType().name());
                ps2.setInt(4, userID);
                ps2.setNull(5, Types.INTEGER);
                ps2.executeUpdate();
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void edit(Reimbursement reimbursement) {
        String sql = "UPDATE reimbursement SET rmb_description = ?, amount = ?, rmb_type = ? WHERE id = ?";

        try (Connection con = postgresConn.getInstance().getConnection();PreparedStatement ps = con.prepareStatement(sql);) {

            ps.setString(1, reimbursement.getDescription());
            ps.setDouble(2, reimbursement.getAmount());
            ps.setString(3, reimbursement.getType().name());
            ps.setInt(4, reimbursement.getID());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void approveDeny(Reimbursement reimbursement) {
        int userID = 0;
        String sql = "SELECT id FROM users where username = ?";
        String sql2 = "UPDATE reimbursement SET rmb_status = ?, resolver_id = ? WHERE id = ?";
        try (Connection con = postgresConn.getInstance().getConnection();PreparedStatement ps = con.prepareStatement(sql);
             PreparedStatement ps2 = con.prepareStatement(sql2)) {
            ps.setString(1, reimbursement.getResolver());
            try (ResultSet rs = ps.executeQuery();){
                if(rs.next()){
                    userID = rs.getInt("id");
                }else {
                    throw new SQLException("Department" + reimbursement.getResolver()+" not found");
                }
            }catch (SQLException e){
                throw new RuntimeException(e);
            }

            ps2.setString(1, reimbursement.getStatus().name());
            ps2.setInt(2, userID);
            ps2.setInt(3, reimbursement.getID());
            ps2.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public List<Reimbursement> view(String username) {
        List<Reimbursement> reimbursements = new ArrayList<>();
        String sql = "select * from reimbursement r where r.author_id = (select id from users where username = ?)";
        try (Connection con = postgresConn.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);) {

            ps.setString(1, username);

            try(ResultSet rs = ps.executeQuery();){
                while(rs.next()) {
                    Reimbursement reimbursement = new Reimbursement();

                    reimbursement.setAuthor(username);
                    reimbursement.setResolver(rs.getString("resolver_id"));

                    reimbursement.setID(rs.getInt("id"));
                    reimbursement.setDescription(rs.getString("rmb_description"));
                    reimbursement.setAmount(rs.getDouble("amount"));
                    reimbursement.setType(ReimbursementType.valueOf(rs.getString("rmb_type").toUpperCase()));
                    reimbursement.setStatus(ReimbursementStatus.valueOf(rs.getString("rmb_status").toUpperCase()));
                    reimbursements.add(reimbursement);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return reimbursements;
    }
    public List<Reimbursement> viewAll() {
        List<Reimbursement> reimbursements = new ArrayList<>();
        String sql = "SELECT * FROM reimbursement";
        try (Connection con = postgresConn.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery();) {

            while(rs.next()) {
                Reimbursement reimbursement = new Reimbursement();

                reimbursement.setAuthor(rs.getString("author_id"));
                reimbursement.setResolver(rs.getString("resolver_id"));

                reimbursement.setID(rs.getInt("id"));
                reimbursement.setDescription(rs.getString("rmb_description"));
                reimbursement.setAmount(rs.getDouble("amount"));
                reimbursement.setType(ReimbursementType.valueOf(rs.getString("rmb_type")));
                reimbursement.setStatus(ReimbursementStatus.valueOf(rs.getString("rmb_status")));
                //reimbursement.setDepartment(rs.getString("author_department"));
                reimbursements.add(reimbursement);
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return reimbursements;
    }
}
