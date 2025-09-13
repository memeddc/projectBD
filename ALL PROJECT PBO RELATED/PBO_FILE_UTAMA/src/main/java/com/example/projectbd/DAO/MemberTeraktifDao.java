package com.example.projectbd.DAO;

import com.example.projectbd.beans.MemberTeraktif;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class MemberTeraktifDao {
    public static Map<String, Object[]> getAllArrayObject(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select mm.member_name , sum(o.point) as \"pendapatan_poin\"\n" +
                "from \"order\" o\n" +
                "join membership mm on o.membership_id_member = mm.id_member\n" +
                "where \"date\" between ? and ? \n" +
                "group by mm.member_name\n" +
                "order by \"pendapatan_poin\" desc";
        Map<String, Object[]> listData = new TreeMap<String, Object[]>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            int i = 1;
            while(rs.next()) {
                Object[] object = new Object[2];
                object[0] = rs.getString("member_name");
                object[1] = rs.getInt("pendapatan_poin");
                listData.put(String.valueOf(i), object);
                i++;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listData;
    }
    public static ArrayList<MemberTeraktif> getAll(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select mm.member_name , sum(o.point) as \"pendapatan_poin\"\n" +
                "from \"order\" o\n" +
                "join membership mm on o.membership_id_member = mm.id_member\n" +
                "where \"date\" between ? and ? \n" +
                "group by mm.member_name\n" +
                "order by \"pendapatan_poin\" desc";
        ArrayList<MemberTeraktif> listMostActiveMember = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            while(rs.next()) {
                MemberTeraktif data = new MemberTeraktif();
                data.setNama(rs.getString("member_name"));
                data.setPoin(rs.getInt("pendapatan_poin"));
                listMostActiveMember.add(data);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listMostActiveMember;
    }
}
