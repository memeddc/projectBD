package com.example.projectbd.DAO;

import com.example.projectbd.beans.SizeBev;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SizeBevDao {
    public static ArrayList<SizeBev> getAllSize(Connection con){
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select * from size_bev where status_aktif = 1";
        ArrayList<SizeBev> listSizeBev = new ArrayList<>();
        try{
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while(rs.next()){
                SizeBev sizeBev = new SizeBev();
                sizeBev.setId(rs.getInt("id_size_bev"));
                sizeBev.setName(rs.getString("size_bev"));
                listSizeBev.add(sizeBev);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps,rs);
        }
        return listSizeBev;
    }

    public static void deleteSize(Connection con, SizeBev sizeBev) {
        PreparedStatement ps = null;
        String query = "update size_bev set status_aktif=0 WHERE id_size_bev = ?";
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, sizeBev.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    public static void updateSize (Connection con, String[] params) {
        PreparedStatement statement = null;
        String query = "UPDATE size_bev SET " +
                "size_bev = ? " +
                "WHERE id_size_bev = ?";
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

    public static void addSize(Connection con,SizeBev sizeBev) {
        PreparedStatement ps = null;
        String query = "insert into size_bev (size_bev) values (?)";
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, sizeBev.getName());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }
}

