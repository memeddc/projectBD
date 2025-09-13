package com.example.projectbd.DAO;

import com.example.projectbd.beans.*;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDetailsDAO {

    public static int getPriceBevId(BeverageObject beverage, SizeObject size) {
        String query = "SELECT id_price_bev FROM price_bev WHERE beverage_id_beverage = ? AND size_bev_id_size_bev = ? AND status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, beverage.getId());
            preparedStatement.setInt(2, size.getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt("id_price_bev");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static double getPriceByBeverageAndSize(int beverageId, int sizeId) {
        String query = "SELECT price_bev FROM price_bev WHERE beverage_id_beverage = ? AND size_bev_id_size_bev = ? AND status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, beverageId);
            preparedStatement.setInt(2, sizeId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getDouble("price_bev");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public List<BeverageObject> getAllBeverages() {
        List<BeverageObject> beverages = new ArrayList<>();
        String query = "SELECT DISTINCT ON (b.name_beverage) b.*, p.price_bev " +
                "FROM beverage b " +
                "JOIN price_bev p ON b.id_beverage = p.beverage_id_beverage " +
                "WHERE b.status_aktif = 1 AND p.status_aktif = 1";

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                BeverageObject beverage = new BeverageObject();
                beverage.setId(resultSet.getInt("id_beverage"));
                beverage.setName(resultSet.getString("name_beverage"));
                beverage.setPrice(resultSet.getDouble("price_bev"));
                beverages.add(beverage);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return beverages;
    }

    public static int getPriceAddOnId(AddsonObject addOn, SizeAddOnObject sizeAddOn) {
        String query = "SELECT id_price_ao FROM price_add_ons WHERE add_ons_id_addons = ? AND size_add_ons_id_size_ao = ? AND status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, addOn.getId());
            preparedStatement.setInt(2, sizeAddOn.getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt("id_price_ao");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static int getPriceAO(AddsonObject addOn, SizeAddOnObject sizeAddOn) {
        String query = "SELECT price_ao FROM price_add_ons WHERE add_ons_id_addons = ? AND size_add_ons_id_size_ao = ? AND status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, addOn.getId());
            preparedStatement.setInt(2, sizeAddOn.getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt("price_ao");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static double calculateTotalPrice(int orderNumber) {
        String query = "SELECT SUM(price_bev_after_disc) AS total_price FROM order_detail WHERE order_number_order = ? AND status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, orderNumber);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getDouble("total_price");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public static int insertOrderDetailAndGetId(AddObjectDetail detail, int orderNumber) {
        String query = "INSERT INTO order_detail (jumlah, note, price_bev_after_disc, price_ao, disc_bev_amount, order_number_order, price_bev_id_price_bev, price_add_ons_id_price_ao, promo_id_promo, status_aktif) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 1)";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setInt(1, detail.getJumlah());
            preparedStatement.setString(2, detail.getNotes());
            preparedStatement.setDouble(3, detail.getPriceAfterDiscount());

            if (detail.getAddOn() != null && detail.getSizeAddOn() != null) {
                preparedStatement.setInt(4, getPriceAO(detail.getAddOn(), detail.getSizeAddOn()));
                preparedStatement.setInt(8, getPriceAddOnId(detail.getAddOn(), detail.getSizeAddOn()));
            } else {
                preparedStatement.setNull(4, java.sql.Types.INTEGER);
                preparedStatement.setNull(8, java.sql.Types.INTEGER);
            }

            double discountPct = detail.getPromo() != null ? detail.getPromo().getDiscountPct() : 0.0;
            preparedStatement.setDouble(5, discountPct);
            preparedStatement.setInt(6, orderNumber);
            preparedStatement.setInt(7, getPriceBevId(detail.getBeverage(), detail.getSize()));

            if (detail.getPromoId() != null) {
                preparedStatement.setInt(9, detail.getPromoId());
            } else {
                preparedStatement.setNull(9, java.sql.Types.INTEGER);
            }

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static boolean deleteOrderDetail(int idDetail) {
        String query = "DELETE FROM order_detail WHERE id_detail = ? AND status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, idDetail);
            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}