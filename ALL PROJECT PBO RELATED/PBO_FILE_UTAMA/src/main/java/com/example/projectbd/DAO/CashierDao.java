package com.example.projectbd.DAO;

import com.example.projectbd.beans.Cashier;
import com.example.projectbd.beans.CashierObject;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CashierDao {

    public List<CashierObject> getAllCashiers() {
        List<CashierObject> cashiers = new ArrayList<>();
        String query = "SELECT * FROM cashier WHERE status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                CashierObject cashier = new CashierObject();
                cashier.setId(resultSet.getInt("id_cashier"));
                cashier.setName(resultSet.getString("name_cashier"));
                // Set properti lain jika ada
                cashiers.add(cashier);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cashiers;
    }

    public int getCashierIdByName(String name) {
        String query = "SELECT id_cashier FROM cashier WHERE name_cashier = ? AND status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    System.out.println("insdsdsi" + resultSet.getInt("id_cashier"));
                    return resultSet.getInt("id_cashier");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static ArrayList<Cashier> getAll(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM cashier WHERE status_aktif = 1 ORDER BY id_cashier";
        ArrayList<Cashier> listCashier = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                Cashier cashier = new Cashier();
                cashier.setId_cashier(rs.getInt("id_cashier"));
                cashier.setName_cashier(rs.getString("name_cashier"));
                cashier.setUsername(rs.getString("username"));
                cashier.setPassword(rs.getString("password"));
                listCashier.add(cashier);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listCashier;
    }

    public static void save(Connection con, Cashier cashier) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "INSERT INTO cashier (name_cashier, username, password) VALUES (?, ?, ?)";
        try {
            ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, cashier.getName_cashier());
            ps.setString(2, cashier.getUsername());
            ps.setString(3, cashier.getPassword());
            ps.executeUpdate();

            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int generatedId = rs.getInt(1);
                cashier.setId_cashier(generatedId);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
    }

    public static void update(Connection con, String[] params) {
        PreparedStatement ps = null;
        String query = "UPDATE cashier SET name_cashier = ?, username = ?, password = ? WHERE id_cashier = ?";

        try {
            ps = con.prepareStatement(query);
            ps.setString(1, params[0]);
            ps.setString(2, params[1]);
            ps.setString(3, params[2]);
            ps.setInt(4, Integer.parseInt(params[3]));
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    public static void delete(Cashier cashier) {
        PreparedStatement ps = null;
        String query = "UPDATE cashier SET status_aktif = 0 WHERE id_cashier = ?";
        try {
            Connection con = ConnectionManager.getConnection();
            ps = con.prepareStatement(query);
            ps.setInt(1, cashier.getId_cashier());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    // LOGIN PAGE
    public static boolean confirmLogin(Connection con, String username, String password) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM cashier WHERE username = ? AND password = ? AND status_aktif = 1";
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();
            return rs.next(); // Jika menemukan suatu row, akan return true
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            ConnectionManager.close(ps, rs);
        }
    }
}