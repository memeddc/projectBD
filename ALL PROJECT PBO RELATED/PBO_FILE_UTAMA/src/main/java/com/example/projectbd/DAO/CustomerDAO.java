package com.example.projectbd.DAO;
import com.example.projectbd.beans.CustomerObjeck;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import com.example.projectbd.utils.ConnectionManager;
public class CustomerDAO {
    public static ArrayList<CustomerObjeck> getAll(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT id_member, member_name, phone_number, total_point FROM member_table";
        ArrayList<CustomerObjeck> members = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                CustomerObjeck member = new CustomerObjeck();
                member.setId(rs.getInt("id_member"));
                member.setMemberName(rs.getString("member_name"));
                member.setPhoneNumber(rs.getString("phone_number"));
                member.setTotalPoint(rs.getInt("total_point"));
                members.add(member);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps,rs);
        }
        return members;
    }


}
