package com.example.projectbd.DAO;

import com.example.projectbd.beans.Promo;
import com.example.projectbd.beans.PromoObject;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PromoDao {
    public static List<PromoObject> getPromosByBeverageIdAndCategoryId(int beverageId, int categoryId) {
        List<PromoObject> promos = new ArrayList<>();
        String query = "SELECT p.id_promo, p.promo_name, p.discount_pct FROM promo p " +
                "WHERE p.status_aktif = 1 AND (p.beverage_id_beverage = ? OR p.category_bev_id_category = ?)";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, beverageId);
            preparedStatement.setInt(2, categoryId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    PromoObject promo = new PromoObject();
                    promo.setId(resultSet.getInt("id_promo"));
                    promo.setName(resultSet.getString("promo_name"));
                    promo.setDiscountPct(resultSet.getFloat("discount_pct"));
                    promos.add(promo);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return promos;
    }
    public static ArrayList<Promo> getAll(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM promo " +
                "WHERE status_aktif = 1 " +
                "ORDER BY id_promo";
        ArrayList<Promo> listPromo = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                Promo promo = new Promo();
                promo.setId_promo(rs.getInt("id_promo"));
                promo.setPromo_name(rs.getString("promo_name"));
                promo.setStart_date(rs.getString("start_date"));
                promo.setEnd_date(rs.getString("end_date"));
                promo.setDiscount_pct(rs.getDouble("discount_pct"));
                listPromo.add(promo);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listPromo;
    }

    public static void save(Connection con, Promo promo) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "INSERT INTO promo " +
                "(promo_name, discount_pct, start_date, end_date, beverage_id_beverage, category_bev_id_category, payment_id_payment)" +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, promo.getPromo_name());
            ps.setDouble(2, promo.getDiscount_pct());
            ps.setDate(3, Date.valueOf(promo.getStart_date()));
            ps.setDate(4, Date.valueOf(promo.getEnd_date()));
            ps.setObject(5, promo.getBeverage_id_beverage(), Types.INTEGER);
            ps.setObject(6,promo.getCategory_bev_id_category(), Types.INTEGER);
            ps.setObject(7, promo.getPayment_id_payment(), Types.INTEGER);
            ps.executeUpdate();

            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int generatedId = rs.getInt(1);
                promo.setId_promo(generatedId);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
    }

    public static List<PromoObject> getPromosByPaymentId(int paymentId) {
        List<PromoObject> promos = new ArrayList<>();
        String query = "SELECT * FROM promo WHERE payment_id_payment = ? AND status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, paymentId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    PromoObject promo = new PromoObject();
                    promo.setId(resultSet.getInt("id_promo"));
                    promo.setName(resultSet.getString("promo_name"));
                    promo.setDiscountPct(resultSet.getFloat("discount_pct"));
                    promos.add(promo);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return promos;
    }

    public static void update(Connection con, String[] params) {
        PreparedStatement ps = null;
        String query = "UPDATE promo SET promo_name = ?, start_date = ?, end_date = ?, discount_pct = ?, " +
                "beverage_id_beverage = ?, category_bev_id_category = ?, payment_id_payment = ? " +
                "WHERE id_promo = ?";

        try {
            ps = con.prepareStatement(query);
            ps.setString(1, params[0]);
            ps.setDate(2, Date.valueOf(params[1]));
            ps.setDate(3, Date.valueOf(params[2]));
            ps.setDouble(4, Double.parseDouble(params[3]));
            ps.setObject(5, params[4] != null && !params[4].isEmpty() ? Integer.parseInt(params[4]) : null, Types.INTEGER);
            ps.setObject(6, params[5] != null && !params[5].isEmpty() ? Integer.parseInt(params[5]) : null, Types.INTEGER);
            ps.setObject(7, params[6] != null && !params[6].isEmpty() ? Integer.parseInt(params[6]) : null, Types.INTEGER);
            ps.setInt(8, Integer.parseInt(params[7]));
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }



    public static void delete(Promo promo) {
        PreparedStatement statement = null;
        String query = "UPDATE promo SET status_aktif = 0 WHERE id_promo = ?";

        try {
            Connection con = ConnectionManager.getConnection();
            statement = con.prepareStatement(query);
            statement.setInt(1, promo.getId_promo());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(statement);
        }
    }

    public static Integer getBeverageId(Connection con, String beverageName) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT id_beverage FROM beverage WHERE name_beverage = ?";
        Integer selectedId = null;
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, beverageName);
            rs = ps.executeQuery();
            while (rs.next()) {
                selectedId = rs.getInt("id_beverage");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return selectedId;
    }

    public static Integer getCategoryId(Connection con, String categoryName) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT id_category FROM category_bev WHERE category_name = ?";
        Integer selectedId = null;
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, categoryName);
            rs = ps.executeQuery();
            while (rs.next()) {
                selectedId = rs.getInt("id_category");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return selectedId;
    }

    public static Integer getPaymentId(Connection con, String paymentName) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT id_payment FROM payment WHERE payment_type = ?";
        Integer selectedId = null;
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, paymentName);
            rs = ps.executeQuery();
            while (rs.next()) {
                selectedId = rs.getInt("id_payment");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return selectedId;
    }

}

