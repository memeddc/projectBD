package com.example.projectbd.DAO;

import com.example.projectbd.beans.Beverage;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;

public class BeverageDao {

    public static int getCategoryIdByBeverageId(int beverageId) {
        String query = "SELECT category_bev_id_category FROM beverage WHERE id_beverage = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, beverageId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt("category_bev_id_category");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static Beverage get(Connection con, long id) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM beverage WHERE id_beverage = ? and status_aktif = 1";
        Beverage beverage = null;
        try {
            ps = con.prepareStatement(query);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                beverage= new Beverage();
                beverage.setId(rs.getInt("id_beverage"));
                beverage.setName(rs.getString("name_beverage"));
                beverage.setCategory(rs.getString("category_name"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps,rs);
        }
        return beverage;
    }
    public static ArrayList<Beverage> getAll(Connection con){
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select id_beverage, name_beverage, category_name " +
                "from beverage b " +
                "join category_bev cb on b.category_bev_id_category = cb.id_category where b.status_aktif=1 and cb.status_aktif=1";
        ArrayList<Beverage> listBeverage = new ArrayList<>();
        try{
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while(rs.next()){
                Beverage beverage = new Beverage();
                beverage.setId(rs.getInt("id_beverage"));
                beverage.setName(rs.getString("name_beverage"));
                beverage.setCategory(rs.getString("category_name"));
                listBeverage.add(beverage);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps,rs);
        }
        return listBeverage;
    }

    public static ArrayList<Beverage> getAllBeverages(Connection con) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select name_beverage from beverage";
        ArrayList<Beverage> listBeverage = new ArrayList<>();
        try {
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                Beverage beverage = new Beverage();
                beverage.setName(rs.getString("name_beverage"));
                listBeverage.add(beverage);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.close(ps, rs);
        }
        return listBeverage;
    }


    public static void delete(Connection con, Beverage beverage) {
        PreparedStatement ps = null;
        String query = "update beverage set status_aktif=0 WHERE id_beverage = ?";
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, beverage.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }


    public static void update(Connection con, String[] params) {
        PreparedStatement statement = null;
        String query = "UPDATE beverage SET " +
                "name_beverage = ? , category_bev_id_category = (select id_category from category_bev where category_name=?)" +
                "WHERE id_beverage = ?";
        try {
            statement = con.prepareStatement(query);
            statement.setString(1, params[0]);
            statement.setString(2, params[1]);
            statement.setInt(3, Integer.parseInt(params[2]));
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(statement);
        }
    }

    public static void add(Connection con,Beverage beverage) {
        PreparedStatement ps = null;
        String query = "insert into beverage (name_beverage, category_bev_id_category) values (?, (select id_category from category_bev where category_name=?))";
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, beverage.getName());
            ps.setString(2,beverage.getCategory());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }
}

