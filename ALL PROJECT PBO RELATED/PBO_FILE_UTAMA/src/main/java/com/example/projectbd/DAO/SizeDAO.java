package com.example.projectbd.DAO;

import com.example.projectbd.beans.SizeObject;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SizeDAO {
    public List<SizeObject> getAllSizes() {
        List<SizeObject> sizes = new ArrayList<>();
        String query = "SELECT * FROM size_bev";

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                SizeObject size = new SizeObject();
                size.setId(resultSet.getInt("id_size_bev"));
                size.setSizeName(resultSet.getString("size_bev"));

                if (size.getSizeName() != null) {
                    sizes.add(size);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sizes;
    }
}
