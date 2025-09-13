package com.example.projectbd.DAO;

import com.example.projectbd.beans.KombinasiBev;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class KombinasiBevDao {
    public static Map<String, Object[]> getAllArrayObject(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select data_satuan.name_beverage, coalesce(data_satuan.name_addons, '') as name_addons,  sum(banyak) as total\n" +
                "from\n" +
                "(select name_beverage, name_addons, jumlah*count(price_bev_id_price_bev) as banyak\n" +
                "from order_detail od\n" +
                "left join price_bev pb on od.price_bev_id_price_bev = pb.id_price_bev\n" +
                "left join price_add_ons pao on od.price_add_ons_id_price_ao = pao.id_price_ao\n" +
                "left join beverage b on pb.beverage_id_beverage = b.id_beverage\n" +
                "left join add_ons ao on pao.add_ons_id_addons = ao.id_addons\n" +
                "left join \"order\" o on od.order_number_order = o.number_order\n" +
                "where \"date\" between ? and ? \n" +
                "group by name_beverage, name_addons,jumlah) as data_satuan\n" +
                "group by data_satuan.name_beverage, data_satuan.name_addons\n" +
                "order by data_satuan.name_beverage, data_satuan.name_addons, total";
        Map<String, Object[]> listData = new TreeMap<String, Object[]>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            int i = 1;
            while(rs.next()) {
                Object[] object = new Object[3];
                object[0] = rs.getString("name_beverage");
                object[1] = rs.getString("name_addons");
                object[2] = rs.getInt("total");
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
    public static ArrayList<KombinasiBev> getAll(Connection con, LocalDate start, LocalDate end) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select data_satuan.name_beverage, coalesce(data_satuan.name_addons, '') as name_addons,  sum(banyak) as total\n" +
                "from\n" +
                "(select name_beverage, name_addons, jumlah*count(price_bev_id_price_bev) as banyak\n" +
                "from order_detail od\n" +
                "left join price_bev pb on od.price_bev_id_price_bev = pb.id_price_bev\n" +
                "left join price_add_ons pao on od.price_add_ons_id_price_ao = pao.id_price_ao\n" +
                "left join beverage b on pb.beverage_id_beverage = b.id_beverage\n" +
                "left join add_ons ao on pao.add_ons_id_addons = ao.id_addons\n" +
                "left join \"order\" o on od.order_number_order = o.number_order\n" +
                "where \"date\" between ? and ? \n" +
                "group by name_beverage, name_addons,jumlah) as data_satuan\n" +
                "group by data_satuan.name_beverage, data_satuan.name_addons\n" +
                "order by data_satuan.name_beverage, data_satuan.name_addons, total";
        ArrayList<KombinasiBev> listKomb = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            rs = ps.executeQuery();
            while(rs.next()) {
                KombinasiBev data = new KombinasiBev();
                data.setBev(rs.getString("name_beverage"));
                data.setAddOns(rs.getString("name_addons"));
                data.setTotal(rs.getInt("total"));
                listKomb.add(data);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listKomb;
    }
}
