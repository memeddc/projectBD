package com.example.projectbd.DAO;

import com.example.projectbd.beans.LaporanCashier;
import com.example.projectbd.beans.LaporanPromo;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class LaporanCashierDao {
    public static ArrayList<LaporanCashier> getAll(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT ca.id_cashier, ca.name_cashier, COUNT(o.cashier_id_cashier) as total_customers\n" +
                "FROM cashier ca\n" +
                "JOIN \"order\" o ON ca.id_cashier = o.cashier_id_cashier\n" +
                "WHERE o.date between ? AND ? AND  ca.status_aktif = 1\n" +
                "GROUP BY ca.id_cashier, ca.name_cashier\n" +
                "ORDER BY total_customers desc";
        ArrayList<LaporanCashier> listLaporanCashier = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            while (rs.next()) {
                LaporanCashier cashier = new LaporanCashier();
                cashier.setId_cashier(rs.getInt("id_cashier"));
                cashier.setName_cashier(rs.getString("name_cashier"));
                cashier.setTotal_customers(rs.getInt("total_customers"));
                listLaporanCashier.add(cashier);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listLaporanCashier;
    }

    public static Map<String, Object[]> getAllArrayObject(Connection con, LocalDate  start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT ca.id_cashier, ca.name_cashier, COUNT(o.cashier_id_cashier) as total_customers\n" +
                "FROM cashier ca\n" +
                "JOIN \"order\" o ON ca.id_cashier = o.cashier_id_cashier\n" +
                "WHERE o.date between ? and ? AND  ca.status_aktif = 1\n" +
                "GROUP BY ca.id_cashier, ca.name_cashier\n" +
                "ORDER BY total_customers desc";
        Map<String, Object[]> listLaporanCashier = new TreeMap<String, Object[]>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            int i = 1;
            while(rs.next()) {
                Object[] object = new Object[3];
                object[0] = rs.getInt("id_cashier");
                object[1] = rs.getString("name_cashier");
                object[2] = rs.getInt("total_customers");
                listLaporanCashier.put(String.valueOf(i), object);
                i++;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listLaporanCashier;
    }
}