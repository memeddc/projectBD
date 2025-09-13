package com.example.projectbd.DAO;

import com.example.projectbd.beans.SizeAo;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SizeAoDao {
    public static ArrayList<SizeAo> getAllSize(Connection con){
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query = "select * from size_add_ons where status_aktif = 1";
        ArrayList<SizeAo> listSizeAo = new ArrayList<>();
        try{
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();
            while(rs.next()){
                SizeAo sizeAo = new SizeAo();
                sizeAo.setId(rs.getInt("id_size_ao"));
                sizeAo.setName(rs.getString("size_ao"));
                listSizeAo.add(sizeAo);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps,rs);
        }
        return listSizeAo;
    }

    public static void deleteSize(Connection con, SizeAo sao) {
        PreparedStatement ps = null;
        String query = "update size_add_ons set status_aktif=0 WHERE id_size_ao = ?";
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, sao.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }

    public static void updateSize (Connection con, String[] params) {
        PreparedStatement statement = null;
        String query = "UPDATE size_add_ons SET " +
                "size_ao = ? " +
                "WHERE id_size_ao = ? and status_aktif = 1";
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

    public static void addSize(Connection con,SizeAo sizeAo) {
        PreparedStatement ps = null;
        String query = "insert into size_add_ons (size_ao) values (?)";
        try {
            ps = con.prepareStatement(query);
            ps.setString(1, sizeAo.getName());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close(ps);
        }
    }
}

