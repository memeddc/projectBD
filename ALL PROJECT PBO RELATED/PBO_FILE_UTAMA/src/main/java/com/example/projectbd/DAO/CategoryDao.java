package com.example.projectbd.DAO;

import com.example.projectbd.beans.Category;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;

public class CategoryDao {
    public static Category get(Connection con, long id) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "SELECT * FROM category_bev WHERE id_category = ? and status_aktif = 1";
        Category category = null;
        try {
            ps = con.prepareStatement(query);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                category= new Category();
                category.setId(rs.getInt("id_category"));
                category.setCategory(rs.getString("category_name"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps,rs);
        }
        return category;
    }
    public static ArrayList<Category> getAll(Connection con){
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select * from category_bev where status_aktif = 1";
        ArrayList<Category> listCategory = new ArrayList<>();
        try{
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while(rs.next()){
                Category category = new Category();
                category.setId(rs.getInt("id_category"));
                category.setCategory(rs.getString("category_name"));
                listCategory.add(category);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps,rs);
        }
        return listCategory;
    }


    public static void deleteCategory(Connection con, Category category) {
        PreparedStatement ps = null;
        String query = "update category_bev set status_aktif=0 WHERE id_category = ?";
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, category.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    public static void update(Connection con, String[] params) {
        PreparedStatement statement = null;
        String query = "UPDATE category_bev SET " +
                "category_name = ? " +
                "WHERE id_category = ?";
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

    public static void add(Connection con, Category category) {
        PreparedStatement ps = null;
        String query = "insert into category_bev (category_name) values (?)";
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, category.getCategory());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    public static ArrayList<String> getAllName(Connection con){
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select category_name from category_bev where status_aktif=1";
        ArrayList<String> listCategories = new ArrayList<>();
        try{
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while(rs.next()){
                String category = rs.getString("category_name");
                listCategories.add(category);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps,rs);
        }
        return listCategories;
    }
}

