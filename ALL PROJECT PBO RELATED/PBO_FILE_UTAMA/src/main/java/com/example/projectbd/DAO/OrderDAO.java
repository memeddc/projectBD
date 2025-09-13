package com.example.projectbd.DAO;

import com.example.projectbd.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderDAO {
    private static Connection connection;

    public OrderDAO(Connection connection) {
        this.connection = connection;
        if (this.connection == null) {
            throw new IllegalArgumentException("Connection cannot be null");
        }
    }

    public int insertOrder(int paymentId, String custName, int cashierId, Integer membershipId) {
        String query = "INSERT INTO \"order\" (payment_id_payment, cust_name, cashier_id_cashier, membership_id_member, total_price, payment_amount, status_aktif) VALUES (?, ?, ?, ?, 0, 0, 1) RETURNING number_order";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, paymentId);
            preparedStatement.setString(2, custName);
            preparedStatement.setInt(3, cashierId);
            if (membershipId != null) {
                preparedStatement.setInt(4, membershipId);
            } else {
                preparedStatement.setNull(4, java.sql.Types.INTEGER);
            }
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt("number_order");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Failed to execute insert query. Payment ID: " + paymentId + ", Customer Name: " + custName + ", Cashier ID: " + cashierId + ", Membership ID: " + membershipId);
        }
        return -1;
    }

    public static boolean updateOrder(int numberOrder) {
        String query = "UPDATE \"order\" SET date = CURRENT_DATE, time = CURRENT_TIME, total_price = 99999 WHERE number_order = ? AND status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, numberOrder);
            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean updateOrderWithPayment(int orderNumber, double totalPrice, double change, double paymentAmount, int point, int paymentId) {
        String query = "UPDATE \"order\" SET total_price = ?, change = ?, payment_amount = ?, point = ?, payment_id_payment = ? WHERE number_order = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setDouble(1, totalPrice);
            preparedStatement.setDouble(2, change);
            preparedStatement.setDouble(3, paymentAmount);
            preparedStatement.setInt(4, point);
            preparedStatement.setInt(5, paymentId);
            preparedStatement.setInt(6, orderNumber);
            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
