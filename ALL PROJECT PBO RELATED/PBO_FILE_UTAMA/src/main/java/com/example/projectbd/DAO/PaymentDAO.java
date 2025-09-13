package com.example.projectbd.DAO;

import com.example.projectbd.beans.Payment;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PaymentDAO {
    public static ArrayList<Payment> getAllPayments(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT payment_type FROM payment";
        ArrayList<Payment> listPayment = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                Payment payment = new Payment();
                payment.setPayment_type(rs.getString("payment_type"));
                listPayment.add(payment);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listPayment;
    }
}

