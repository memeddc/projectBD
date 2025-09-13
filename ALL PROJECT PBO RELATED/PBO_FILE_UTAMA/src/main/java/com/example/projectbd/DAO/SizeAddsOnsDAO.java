package com.example.projectbd.DAO;

import com.example.projectbd.beans.SizeAddOnObject;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SizeAddsOnsDAO {
        public List<SizeAddOnObject> getSizesByAddOnId(int addOnId) {
            List<SizeAddOnObject> sizes = new ArrayList<>();
            String query = "SELECT sa.id_size_ao, sa.size_ao FROM size_add_ons sa " +
                    "JOIN price_add_ons pao ON sa.id_size_ao = pao.size_add_ons_id_size_ao " +
                    "WHERE pao.add_ons_id_addons = ? AND sa.status_aktif = 1";
            try (Connection connection = ConnectionManager.getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setInt(1, addOnId);
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    SizeAddOnObject size = new SizeAddOnObject();
                    size.setId(resultSet.getInt("id_size_ao"));
                    size.setSizeName(resultSet.getString("size_ao"));
                    sizes.add(size);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return sizes;
        }
    }
