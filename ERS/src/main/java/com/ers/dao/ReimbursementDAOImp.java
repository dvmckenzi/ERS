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
                        throw new SQLException("Department" + reimbursement.getAuthor()+" not found");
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
