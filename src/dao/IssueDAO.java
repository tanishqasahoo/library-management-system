package dao;

import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IssueDAO {

    public List<String> getOverdueBooks() throws SQLException {
        List<String> list = new ArrayList<>();
        String sql = "SELECT i.issue_id, m.name, b.title, i.due_date "
                + "FROM issue i "
                + "JOIN member m ON i.member_id = m.member_id "
                + "JOIN book b ON i.book_id = b.book_id "
                + "WHERE i.return_date IS NULL AND i.due_date < CURDATE()";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int issueId = rs.getInt("issue_id");
                String name = rs.getString("name");
                String title = rs.getString("title");
                Date due = rs.getDate("due_date");

                list.add("Issue " + issueId + " | " + name + " | " + title + " | due: " + due);
            }
        }
        return list;
    }
}