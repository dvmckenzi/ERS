package com.ers.dao;

import com.ers.model.Reimbursement;
import com.ers.model.ReimbursementStatus;
import com.ers.model.ReimbursementType;
import com.ers.utils.postgresConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReimbursementDAOImp {
    public void create(Reimbursement reimbursement) {

        try (Connection con = postgresConn.getInstance().getConnection())
        {

            int userID =0;
            String role="";

            String sql = "SELECT id,userrole FROM users where username = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, reimbursement.getAuthor());
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                userID = rs.getInt("id");
                role = rs.getString("userrole");
            }else {
                throw new SQLException("Department" + reimbursement.getAuthor()+" not found");
            }

            sql = "INSERT INTO reimbursement (rmb_description, amount, rmb_type, rmb_status,author_id,resolver_id) VALUES (?, ?, ?, ?,?,?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, reimbursement.getDescription());
            ps.setDouble(2, reimbursement.getAmount());
            ps.setString(3, reimbursement.getType().name());
            ps.setString(4, "PENDING");
            ps.setInt(5, userID);
            ps.setNull(6, Types.INTEGER);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void edit(Reimbursement reimbursement) {

        String sql = "UPDATE reimbursement SET description = ?, amount = ?, type = ? WHERE id = ?";
        try (Connection con = postgresConn.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);) {

            ps.setString(1, reimbursement.getDescription());
            ps.setDouble(2, reimbursement.getAmount());
            ps.setString(3, reimbursement.getType().name());
            ps.setString(4, reimbursement.getAuthor());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void approve(Reimbursement reimbursement) {
        String sql = "UPDATE reimbursement SET status = ?, resolver = ? WHERE id = ?";
        try (Connection con = postgresConn.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);) {

            ps.setString(1, reimbursement.getStatus().name());
            ps.setString(2, reimbursement.getResolver());
            ps.setInt(3, reimbursement.getID());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void deny(Reimbursement reimbursement) {
        String sql = "UPDATE reimbursement SET status = ?, resolver = ? WHERE id = ?";
        try (Connection con = postgresConn.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);) {

            ps.setString(1, reimbursement.getStatus().name());
            ps.setString(2, reimbursement.getResolver());
            ps.setInt(3, reimbursement.getID());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public List<Reimbursement> view(int authorID) {
        List<Reimbursement> reimbursements = new ArrayList<>();
        String sql = "SELECT *,\n" +
                "       (SELECT username FROM users WHERE users.id = reimbursement.author),\n" +
                "       (SELECT username FROM users WHERE users.id = reimbursement.resolver)\n" +
                "FROM reimbursement\n" +
                "WHERE author = ?";
        try (Connection con = postgresConn.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);) {
            ps.setInt(1, authorID);

            try(ResultSet rs = ps.executeQuery();){
                while(rs.next()) {
                    Reimbursement reimbursement = new Reimbursement();
                    reimbursement.setID(rs.getInt("id"));
                    reimbursement.setDescription(rs.getString("description"));
                    reimbursement.setAmount(rs.getDouble("amount"));
                    reimbursement.setType(ReimbursementType.valueOf(rs.getString("type")));
                    reimbursement.setStatus(ReimbursementStatus.valueOf(rs.getString("status")));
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
        String sql = "SELECT *,\n" +
                "       (SELECT username FROM users WHERE users.id = reimbursement.author),\n" +
                "       (SELECT username FROM users WHERE users.id = reimbursement.resolver)\n" +
                "FROM reimbursement\n";
        try (Connection con = postgresConn.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery();) {
            while(rs.next()) {
                Reimbursement reimbursement = new Reimbursement();
                reimbursement.setID(rs.getInt("id"));
                reimbursement.setDescription(rs.getString("description"));
                reimbursement.setAmount(rs.getDouble("amount"));
                reimbursement.setType(ReimbursementType.valueOf(rs.getString("type")));
                reimbursement.setStatus(ReimbursementStatus.valueOf(rs.getString("status")));
                reimbursements.add(reimbursement);
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return reimbursements;
    }
}
