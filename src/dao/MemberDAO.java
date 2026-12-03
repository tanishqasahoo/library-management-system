package dao;

import model.Member;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    // INSERT (no ID, MySQL generates it)
    public void addMember(String name, String email) throws SQLException {
        String sql = "INSERT INTO member (name, email) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();
        }
    }

    // FIND one member by ID (returns null if not found)
    public Member findById(int id) throws SQLException {
        String sql = "SELECT * FROM member WHERE member_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Member(rs.getInt("member_id"),
                            rs.getString("name"),
                            rs.getString("email"));
                }
            }
        }
        return null;
    }

    // SELECT all
    public List<Member> getAllMembers() throws SQLException {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM member";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Member(rs.getInt("member_id"),
                        rs.getString("name"),
                        rs.getString("email")));
            }
        }
        return list;
    }
}