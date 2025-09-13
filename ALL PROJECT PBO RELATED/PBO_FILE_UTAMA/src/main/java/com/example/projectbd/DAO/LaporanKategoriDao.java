package com.example.projectbd.DAO;

import com.example.projectbd.beans.CategorySales;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class LaporanKategoriDao {
    public static Map<String, Object[]> getAllArrayObject(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select cb.category_name, sum(od.jumlah) as jumlah_pembelian\n" +
                "from order_detail od\n" +
                "join \"order\" o on o.number_order=od.order_number_order\n" +
                "join price_bev pb on od.price_bev_id_price_bev = pb.id_price_bev\n" +
                "join beverage b on pb.beverage_id_beverage = b.id_beverage\n" +
                "join category_bev cb on b.category_bev_id_category = cb.id_category\n" +
                "where \"date\" between ? and ? \n" +
                "group by cb.category_name\n" +
                "order by jumlah_pembelian desc";
        Map<String, Object[]> listData = new TreeMap<>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            int i = 1;
            while(rs.next()) {
                Object[] object = new Object[2];
                object[0] = rs.getString("category_name");
                object[1] = rs.getInt("jumlah_pembelian");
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

    public static ArrayList<CategorySales> getAll(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select cb.category_name, sum(od.jumlah) as jumlah_pembelian\n" +
                "from order_detail od\n" +
                "join \"order\" o on o.number_order=od.order_number_order\n" +
                "join price_bev pb on od.price_bev_id_price_bev = pb.id_price_bev\n" +
                "join beverage b on pb.beverage_id_beverage = b.id_beverage\n" +
                "join category_bev cb on b.category_bev_id_category = cb.id_category\n" +
                "where \"date\" between ? and ? \n" +
                "group by cb.category_name\n" +
                "order by jumlah_pembelian desc";
        ArrayList<CategorySales> listMemberTerlaris = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            while(rs.next()) {
                CategorySales data = new CategorySales();
                data.setCategoryName(rs.getString("category_name"));
                data.setJumlahPembelian(rs.getInt("jumlah_pembelian"));
                listMemberTerlaris.add(data);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listMemberTerlaris;
    }
}