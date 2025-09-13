package com.example.projectbd.DAO;

import com.example.projectbd.beans.LaporanPromo;
import com.example.projectbd.beans.Promo;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class LaporanPromoDao {
    public static ArrayList<LaporanPromo> getAll(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT pr.promo_name, pr.start_date, pr.end_date, COUNT(od.promo_id_promo) as \"total_usage\"\n" +
                "FROM order_detail od\n" +
                "JOIN promo pr ON od.promo_id_promo = pr.id_promo\n" +
                "JOIN \"order\" o ON od.order_number_order = o.number_order\n" +
                "WHERE o.date between ? and ? \n" +
                "GROUP BY pr.promo_name, pr.start_date, pr.end_date\n" +
                "ORDER BY total_usage desc";
        ArrayList<LaporanPromo> listLaporanPromo = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            while (rs.next()) {
                LaporanPromo promo = new LaporanPromo();
                promo.setPromo_name(rs.getString("promo_name"));
                promo.setStart_date(rs.getString("start_date"));
                promo.setEnd_date(rs.getString("end_date"));
                promo.setTotal_usage(rs.getInt("total_usage"));
                listLaporanPromo.add(promo);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listLaporanPromo;
    }

    public static Map<String, Object[]> getAllArrayObject(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT pr.promo_name, pr.start_date, pr.end_date, COUNT(od.promo_id_promo) as \"total_usage\"\n" +
                "FROM order_detail od\n" +
                "JOIN promo pr ON od.promo_id_promo = pr.id_promo\n" +
                "JOIN \"order\" o ON od.order_number_order = o.number_order\n" +
                "WHERE o.date between ? and ? \n" +
                "GROUP BY pr.promo_name, pr.start_date, pr.end_date\n" +
                "ORDER BY total_usage desc";
        Map<String, Object[]> listLaporanPromo = new TreeMap<String, Object[]>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            int i = 1;
            while(rs.next()) {
                Object[] object = new Object[4];
                object[0] = rs.getString("promo_name");
                object[1] = rs.getString("start_date");
                object[2] = rs.getString("end_date");
                object[3] = rs.getInt("total_usage");
                listLaporanPromo.put(String.valueOf(i), object);
                i++;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listLaporanPromo;
    }
}
