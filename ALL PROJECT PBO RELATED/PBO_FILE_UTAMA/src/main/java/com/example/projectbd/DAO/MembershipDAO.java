package com.example.projectbd.DAO;

import com.example.projectbd.beans.MembershipObject;
import com.example.projectbd.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static com.example.projectbd.utils.ConnectionManager.getConnection;

public class MembershipDAO {

    public static boolean updateMemberPoints(int memberId, int additionalPoints) {
        String query = "UPDATE membership SET total_point = total_point + ? WHERE id_member = ?";
        try (PreparedStatement preparedStatement = getConnection().prepareStatement(query)) {
            preparedStatement.setInt(1, additionalPoints);
            preparedStatement.setInt(2, memberId);
            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public MembershipObject getMemberByPhoneNumber(String phoneNumber) {
        MembershipObject membership = null;
        String query = "SELECT * FROM membership WHERE phone_number = ? AND status_aktif = 1";

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, phoneNumber);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    membership = new MembershipObject();
                    membership.setId(resultSet.getInt("id_member"));
                    membership.setName(resultSet.getString("member_name"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return membership;
    }

    public MembershipObject getMembershipByPhoneNumber(String phoneNumber) {
        String query = "SELECT * FROM membership WHERE phone_number = ? AND status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, phoneNumber);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    MembershipObject membership = new MembershipObject();
                    membership.setId(resultSet.getInt("id_member"));
                    membership.setName(resultSet.getString("member_name"));
                    return membership;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<MembershipObject> getAllMemberships() {
        List<MembershipObject> memberships = new ArrayList<>();
        String query = "SELECT id_member, member_name FROM membership WHERE status_aktif = 1";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                MembershipObject membership = new MembershipObject();
                membership.setId(resultSet.getInt("id_member"));
                membership.setName(resultSet.getString("member_name"));
                memberships.add(membership);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return memberships;
    }
}