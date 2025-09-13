package com.example.projectbd.DAO;

import com.example.projectbd.beans.LaporanHariTerlaris;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;


public class LaporanHariDao {
    public static ArrayList<LaporanHariTerlaris> getAll(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT \"day\", TRUNC(SUM(total) / COUNT(\"day\")) as \"average_sales\"\n" +
                "FROM \n" +
                "\t(SELECT o.date, to_char(o.date, 'Day') as \"day\", SUM(od.jumlah) as total\n" +
                "\tFROM \"order\" o \n" +
                "\tJOIN order_detail od ON o.number_order = od.order_number_order\n" +
                "\tWHERE o.date BETWEEN ? AND ?\n" +
                "\tGROUP BY o.date) as tanggal_satuan\n" +
                "GROUP BY tanggal_satuan.day\n" +
                "ORDER BY average_sales DESC";
        ArrayList<LaporanHariTerlaris> listLaporanHari = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            while (rs.next()) {
                LaporanHariTerlaris hari = new LaporanHariTerlaris();
                hari.setDay(rs.getString("day"));
                hari.setAverage_sales(rs.getInt("average_sales"));
                listLaporanHari.add(hari);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listLaporanHari;
    }


    public static Map<String, Object[]> getAllArrayObject(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT \"day\", TRUNC(SUM(total) / COUNT(\"day\")) as \"average_sales\"\n" +
                "FROM \n" +
                "\t(SELECT o.date, to_char(o.date, 'Day') as \"day\", SUM(od.jumlah) as total\n" +
                "\tFROM \"order\" o \n" +
                "\tJOIN order_detail od ON o.number_order = od.order_number_order\n" +
                "\tWHERE o.date BETWEEN ? AND ?\n" +
                "\tGROUP BY o.date) as tanggal_satuan\n" +
                "GROUP BY tanggal_satuan.day\n" +
                "ORDER BY average_sales DESC";
        Map<String, Object[]> listLaporanHari = new TreeMap<String, Object[]>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            int i = 1;
            while(rs.next()) {
                Object[] object = new Object[2];
                object[0] = rs.getString("day");
                object[1] = rs.getString("average_sales");
                listLaporanHari.put(String.valueOf(i), object);
                i++;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listLaporanHari;
    }
}
