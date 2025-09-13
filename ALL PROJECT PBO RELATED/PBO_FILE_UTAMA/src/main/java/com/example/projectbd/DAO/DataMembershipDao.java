package com.example.projectbd.DAO;

import com.example.projectbd.beans.Membership;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DataMembershipDao {
    public static Membership get(Connection con, long id) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM membership WHERE id_member = ? AND status_aktif = 1";
        Membership membership = null;
        try {
            ps = con.prepareStatement(query);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                membership = new Membership();
                membership.setId(rs.getInt("id_member"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps,rs);
        }
        return membership;
    }

    public static ArrayList<Membership> getAll(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT id_member, member_name, phone_number, total_point\n" +
                "FROM membership WHERE status_aktif = 1;";
        ArrayList<Membership> listMember = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                Membership member = new Membership();
                member.setId(rs.getInt("id_member"));
                member.setName(rs.getString("member_name"));
                member.setNoTelp(rs.getString("phone_number"));
                member.setPoin(rs.getInt("total_point"));
                listMember.add(member);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listMember;
    }

    public static void add(Connection con, String[] params) {
        PreparedStatement ps = null;
        String query = "INSERT INTO membership (member_name, phone_number, total_point) VALUES (?, ?, 0)";

        try {
            ps = con.prepareStatement(query);
            ps.setString(1, params[0]); // member_name
            ps.setString(2, params[1]); // phone_number
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    public static void update(Connection con, String[] params) {
        PreparedStatement ps = null;
        String query = "UPDATE membership " +
                "SET member_name = ?, phone_number = ? " +
                "WHERE id_member = ? AND status_aktif = 1";

        try {
            ps = con.prepareStatement(query);
            ps.setString(1, (params[0]));
            ps.setString(2, (params[1]));
            ps.setInt(3, Integer.parseInt(params[2]));
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
}


    public static void delete(Connection con, Membership membership) {
        PreparedStatement ps = null;
        String query = "UPDATE membership SET status_aktif = 0 WHERE id_member = ?";

        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, membership.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }
}
