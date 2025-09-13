package com.example.projectbd.DAO;

import com.example.projectbd.beans.PriceAO;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;

public class DataPriceAddOnsDao {
    public static PriceAO get(Connection con, long id) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM price_add_ons WHERE id_price_ao = ? AND status_aktif = 1";
        PriceAO priceAO = null;
        try {
            ps = con.prepareStatement(query);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                priceAO = new PriceAO();
                priceAO.setId(rs.getInt("id_price_ao"));
                priceAO.setPrice(rs.getInt("price_ao"));
                priceAO.setName(rs.getString("add_ons_id_addons"));
                priceAO.setSize(rs.getString("size_add_ons_id_size_ao"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return priceAO;
    }

    public static ArrayList<PriceAO> getAll(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT p.id_price_ao, a.name_addons, s.size_ao, p.price_ao " +
                "FROM price_add_ons p " +
                "JOIN add_ons a ON p.add_ons_id_addons = a.id_addons " +
                "JOIN size_add_ons s ON p.size_add_ons_id_size_ao = s.id_size_ao " +
                "WHERE p.status_aktif = 1 AND a.status_aktif = 1 AND s.status_aktif = 1;";
        ArrayList<PriceAO> listPriceAO = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                PriceAO addons = new PriceAO();
                addons.setId(rs.getInt("id_price_ao"));
                addons.setName(rs.getString("name_addons"));
                addons.setSize(rs.getString("size_ao"));
                addons.setPrice(rs.getInt("price_ao"));
                listPriceAO.add(addons);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listPriceAO;
    }

    public static ArrayList<String> getAllName(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT name_addons FROM add_ons WHERE status_aktif = 1";
        ArrayList<String> listAddOns = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                String addons = rs.getString("name_addons");
                listAddOns.add(addons);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listAddOns;
    }

    public static ArrayList<String> getAllSizes(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT size_ao FROM size_add_ons WHERE status_aktif = 1";
        ArrayList<String> listSizes = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                String size = rs.getString("size_ao");
                listSizes.add(size);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listSizes;
    }

    public static ArrayList<String> getSizesByAddOn(Connection con, String addOnName) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT size_add_ons.size_ao FROM size_add_ons " +
                "JOIN price_add_ons ON size_add_ons.id_size_ao = price_add_ons.size_add_ons_id_size_ao " +
                "JOIN add_ons ON add_ons.id_addons = price_add_ons.add_ons_id_addons " +
                "WHERE add_ons.name_addons = ? AND size_add_ons.status_aktif = 1";
        ArrayList<String> listSizes = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, addOnName);
            rs = ps.executeQuery();
            while (rs.next()) {
                String size = rs.getString("size_ao");
                listSizes.add(size);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listSizes;
    }

    public static ArrayList<String> getAddOnsBySize(Connection con, String size) throws SQLException {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT name_addons FROM add_ons ao " +
                "JOIN price_add_ons pa ON ao.id_addons = pa.add_ons_id_addons " +
                "JOIN size_add_ons sa ON pa.size_add_ons_id_size_ao = sa.id_size_ao " +
                "WHERE sa.size_ao = ?";
        ArrayList<String> addOns = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, size);
            rs = ps.executeQuery();
            while (rs.next()) {
                addOns.add(rs.getString("name_addons"));
            }
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return addOns;
    }

    public static int add(Connection con, String[] params) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "INSERT INTO price_add_ons (price_ao, add_ons_id_addons, size_add_ons_id_size_ao) " +
                "VALUES (?, (SELECT id_addons FROM add_ons WHERE name_addons = ? LIMIT 1), " +
                "(SELECT id_size_ao FROM size_add_ons WHERE size_ao = ? LIMIT 1)) RETURNING id_price_ao;";
        int generatedId = 0;
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, Integer.parseInt(params[0]));
            ps.setString(2, params[1]);
            ps.setString(3, params[2]);
            rs = ps.executeQuery();

            if (rs.next()) {
                generatedId = rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return generatedId;
    }

    public static void update(Connection con, String[] params) {
        PreparedStatement statement = null;
        String query = "UPDATE price_add_ons " +
                "SET price_ao = ? " +
                "WHERE id_price_ao = ? AND status_aktif = 1";
        try {
            statement = con.prepareStatement(query);
            statement.setInt(1, Integer.parseInt(params[0]));
            statement.setInt(2, Integer.parseInt(params[1]));
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(statement);
        }
    }

    public static void delete(Connection con, PriceAO priceAO) {
        PreparedStatement ps = null;
        String query = "UPDATE price_add_ons SET status_aktif = 0 WHERE id_price_ao = ?";
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, priceAO.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }
}
