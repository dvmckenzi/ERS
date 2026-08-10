package com.ers.dao;

import com.ers.model.Reimbursement;
import com.ers.model.ReimbursementStatus;
import com.ers.model.ReimbursementType;
import com.ers.utils.postgresConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReimbursementDAOImp {
    public void create(Reimbursement reimbursement) {
        String sql =
                "INSERT INTO reimbursement (description, amount, type, author) VALUES (?, ?, ?, ?)";

        try (Connection con = postgresConn.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);) {

            ps.setString(1, reimbursement.getDescription());
            ps.setDouble(2, reimbursement.getAmount());
            ps.setString(3, reimbursement.getType().name());
            ps.setInt(4, reimbursement.getAuthor().getID());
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
            ps.setInt(4, reimbursement.getID());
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
            ps.setInt(2, reimbursement.getResolver().getID());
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
            ps.setInt(2, reimbursement.getResolver().getID());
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
