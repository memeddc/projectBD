package com.example.projectbd.DAO;

import com.example.projectbd.beans.AddOns;
import com.example.projectbd.beans.AddsonObject;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AddOnsDao {

    public static AddOns get(Connection con, long id) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM add_ons WHERE id_addons = ? and status_aktif = 1";
        AddOns addOns = null;
        try {
            ps = con.prepareStatement(query);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                addOns = new AddOns();
                addOns.setId(rs.getInt("id_addons"));
                addOns.setName(rs.getString("name_addons"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return addOns;
    }

    public static ArrayList<AddOns> getAll(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM add_ons WHERE status_aktif = 1";
        ArrayList<AddOns> listAddOns = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                AddOns addOns = new AddOns();
                addOns.setId(rs.getInt("id_addons"));
                addOns.setName(rs.getString("name_addons"));
                listAddOns.add(addOns);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listAddOns;
    }

    public static void delete(Connection con, AddOns addOns) {
        PreparedStatement ps = null;
        String query = "UPDATE add_ons SET status_aktif=0 WHERE id_addons = ?";
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, addOns.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    public static void update(Connection con, String[] params) {
        PreparedStatement statement = null;
        String query = "UPDATE add_ons SET name_addons = ? WHERE id_addons = ?";
        try {
            statement = con.prepareStatement(query);
            statement.setString(1, params[0]);
            statement.setInt(2, Integer.parseInt(params[1]));
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(statement);
        }
    }

    public static void add(Connection con, AddOns addOns) {
        PreparedStatement ps = null;
        String query = "INSERT INTO add_ons (name_addons) VALUES (?)";
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, addOns.getName());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    public List<AddsonObject> getAllAddOns() {
        List<AddsonObject> addOnsList = new ArrayList<>();
        String query = "SELECT * FROM add_ons WHERE status_aktif = 1";

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                AddsonObject addOn = new AddsonObject();
                addOn.setId(resultSet.getInt("id_addons"));
                addOn.setName(resultSet.getString("name_addons"));
                addOnsList.add(addOn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return addOnsList;
    }
}