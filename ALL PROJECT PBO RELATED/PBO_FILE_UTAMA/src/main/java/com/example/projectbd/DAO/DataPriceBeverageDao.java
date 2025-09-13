package com.example.projectbd.DAO;

import com.example.projectbd.beans.PriceAO;
import com.example.projectbd.beans.PriceBeverage;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DataPriceBeverageDao {
    public static PriceBeverage get(Connection con, long id) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM price_bev WHERE id_price_bev = ? AND status_aktif = 1";
        PriceBeverage priceBev = null;
        try {
            ps = con.prepareStatement(query);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                priceBev = new PriceBeverage();
                priceBev.setId(rs.getInt("id_price_bev"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps,rs);
        }
        return priceBev;
    }

    public static ArrayList<PriceBeverage> getAll(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT pb.id_price_bev, b.name_beverage, cb.category_name, sb.size_bev, pb.price_bev\n" +
                "FROM price_bev pb\n" +
                "JOIN beverage b ON pb.beverage_id_beverage = b.id_beverage \n" +
                "JOIN size_bev sb ON pb.size_bev_id_size_bev = sb.id_size_bev\n" +
                "JOIN category_bev cb ON b.category_bev_id_category = cb.id_category\n" +
                "WHERE pb.status_aktif = 1 AND b.status_aktif = 1 AND sb.status_aktif = 1 AND cb.status_aktif = 1;";
        ArrayList<PriceBeverage> listPriceBeverage = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                PriceBeverage priceBev = new PriceBeverage();
                priceBev.setId(rs.getInt("id_price_bev"));
                priceBev.setName(rs.getString("name_beverage"));
                priceBev.setCategory(rs.getString("category_name"));
                priceBev.setSize(rs.getString("size_bev"));
                priceBev.setPrice(rs.getInt("price_bev"));
                listPriceBeverage.add(priceBev);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listPriceBeverage;
    }

    public static ArrayList<String> getAllName(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT name_beverage FROM beverage WHERE status_aktif = 1";
        ArrayList<String> listAddOns = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                String addons = rs.getString("name_beverage");
                listAddOns.add(addons);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listAddOns;
    }

    public static ArrayList<String> getAllSize(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT size_bev FROM size_bev WHERE status_aktif = 1";
        ArrayList<String> listSize = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                String addons = rs.getString("size_bev");
                listSize.add(addons);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listSize;
    }

    public static ArrayList<String> getSizesByBeverage(Connection con, String beverageName) throws SQLException {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT sb.size_bev FROM size_bev sb " +
                "JOIN price_bev pb ON sb.id_size_bev = pb.size_bev_id_size_bev " +
                "JOIN beverage b ON pb.beverage_id_beverage = b.id_beverage " +
                "WHERE b.name_beverage = ?";
        ArrayList<String> sizes = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, beverageName);
            rs = ps.executeQuery();
            while (rs.next()) {
                sizes.add(rs.getString("size_bev"));
            }
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return sizes;
    }

    public static ArrayList<String> getBeveragesBySize(Connection con, String size) throws SQLException {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT name_beverage FROM beverage b " +
                "JOIN price_bev pb ON b.id_beverage = pb.beverage_id_beverage " +
                "JOIN size_bev sb ON pb.size_bev_id_size_bev = sb.id_size_bev " +
                "WHERE sb.size_bev = ?";
        ArrayList<String> beverages = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, size);
            rs = ps.executeQuery();
            while (rs.next()) {
                beverages.add(rs.getString("name_beverage"));
            }
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return beverages;
    }

    public static void add(Connection con, String[] params) {
        PreparedStatement ps = null;
        String query = "INSERT INTO price_bev (price_bev, beverage_id_beverage, size_bev_id_size_bev) " +
                "VALUES (?, (SELECT id_beverage FROM beverage WHERE name_beverage = ? LIMIT 1), " +
                "(SELECT id_size_bev FROM size_bev WHERE size_bev = ? LIMIT 1));";
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, Integer.parseInt(params[0]));
            ps.setString(2, params[1]);
            ps.setString(3, params[2]);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    public static void update(Connection con, String[] params) {
        PreparedStatement ps = null;
        String query = "UPDATE price_bev " +
                "SET price_bev = ? " +
                "WHERE id_price_bev = ? AND status_aktif = 1";
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, Integer.parseInt(params[0]));
            ps.setInt(2, Integer.parseInt(params[1]));
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    public static void delete(Connection con, PriceBeverage priceBev) {
        PreparedStatement ps = null;
        String query = "UPDATE price_bev SET status_aktif = 0 WHERE id_price_bev = ?";
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, priceBev.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }
}
