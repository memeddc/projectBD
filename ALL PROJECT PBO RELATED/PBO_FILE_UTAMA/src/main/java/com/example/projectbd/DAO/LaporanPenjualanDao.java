package com.example.projectbd.DAO;

import com.example.projectbd.beans.LaporanPenjualanAddOns;
import com.example.projectbd.beans.LaporanPenjualanBeverage;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class LaporanPenjualanDao {
    public static ArrayList<LaporanPenjualanBeverage> getAllBev(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select b.name_beverage, sum(od.jumlah) as \"qty\", sum(od.price_bev_after_disc * od.jumlah) as \"total_pendapatan\"\n" +
                "from order_detail od\n" +
                "join \"order\" o on o.number_order=od.order_number_order\n" +
                "join price_bev pb on od.price_bev_id_price_bev = pb.id_price_bev\n" +
                "join beverage b on pb.beverage_id_beverage = b.id_beverage\n" +
                "where \"date\" between ? and ? \n" +
                "group by b.name_beverage \n" +
                "order by qty desc\n";
        ArrayList<LaporanPenjualanBeverage> listLaporanPenjualanBev = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            while (rs.next()) {
                LaporanPenjualanBeverage laporanpenjualanbev = new LaporanPenjualanBeverage();
                laporanpenjualanbev.setName(rs.getString("name_beverage"));
                laporanpenjualanbev.setQty(rs.getInt("qty"));
                laporanpenjualanbev.setTotalPrice(rs.getInt("total_pendapatan"));
                listLaporanPenjualanBev.add(laporanpenjualanbev);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listLaporanPenjualanBev;
    }

    public static ArrayList<LaporanPenjualanAddOns> getAllAddOns(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select ao.name_addons, sum(od.jumlah) as \"qty\", sum(coalesce(od.price_ao,0) * od.jumlah) as \"total_pendapatan\"\n" +
                "from order_detail od\n" +
                "join \"order\" o on o.number_order=od.order_number_order\n" +
                "join price_add_ons pao on od.price_add_ons_id_price_ao = pao.id_price_ao\n" +
                "join add_ons ao on pao.add_ons_id_addons = ao.id_addons\n" +
                "where \"date\" between ? and ? and od.price_add_ons_id_price_ao is not null\n" +
                "group by ao.name_addons \n" +
                "order by qty desc";
        ArrayList<LaporanPenjualanAddOns> listLaporangPenjualanAddOns = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            while (rs.next()) {
                LaporanPenjualanAddOns laporpenjualanaddons = new LaporanPenjualanAddOns();
                laporpenjualanaddons.setName(rs.getString("name_addons"));
                laporpenjualanaddons.setQty(rs.getInt("qty"));
                laporpenjualanaddons.setTotalPrice(rs.getInt("total_pendapatan"));
                listLaporangPenjualanAddOns.add(laporpenjualanaddons);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listLaporangPenjualanAddOns;
    }

    public static Map<String, Object[]> getAllArrayObjectBev(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select b.name_beverage, sum(od.jumlah) as \"qty\", sum(od.price_bev_after_disc * od.jumlah) as \"total_pendapatan\"\n" +
                "from order_detail od\n" +
                "join \"order\" o on o.number_order=od.order_number_order\n" +
                "join price_bev pb on od.price_bev_id_price_bev = pb.id_price_bev\n" +
                "join beverage b on pb.beverage_id_beverage = b.id_beverage\n" +
                "where \"date\" between ? and ? \n" +
                "group by b.name_beverage \n" +
                "order by qty desc\n";
        Map<String, Object[]> listLaporanPenjualanBev = new TreeMap<String, Object[]>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            int i = 1;
            while(rs.next()) {
                Object[] object = new Object[3];
                object[0] = rs.getString("name_beverage");
                object[1] = rs.getString("qty");
                object[2] = rs.getInt("total_pendapatan");
                listLaporanPenjualanBev.put(String.valueOf(i), object);
                i++;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listLaporanPenjualanBev;
    }

    public static Map<String, Object[]> getAllArrayObjectAO(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select ao.name_addons, sum(od.jumlah) as \"qty\", sum(coalesce(od.price_ao,0) * od.jumlah) as \"total_pendapatan\"\n" +
                "from order_detail od\n" +
                "join \"order\" o on o.number_order=od.order_number_order\n" +
                "join price_add_ons pao on od.price_add_ons_id_price_ao = pao.id_price_ao\n" +
                "join add_ons ao on pao.add_ons_id_addons = ao.id_addons\n" +
                "where \"date\" between ? and ?  and od.price_add_ons_id_price_ao is not null\n" +
                "group by ao.name_addons \n" +
                "order by qty desc";
        Map<String, Object[]> listLaporanPenjualanAO = new TreeMap<String, Object[]>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            int i = 1;
            while(rs.next()) {
                Object[] object = new Object[3];
                object[0] = rs.getString("name_addons");
                object[1] = rs.getString("qty");
                object[2] = rs.getInt("total_pendapatan");
                listLaporanPenjualanAO.put(String.valueOf(i), object);
                i++;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listLaporanPenjualanAO;
    }
}
