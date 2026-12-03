package service;

import dao.MemberDAO;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LibraryService {
    private static final int FINE_PER_DAY = 2;
    private static final int LOAN_DAYS = 14;
    private final MemberDAO memberDAO = new MemberDAO();

    // Returns the new issue ID
    public int issueBook(int memberId, int bookId) throws SQLException {
        if (memberDAO.findById(memberId) == null)
            throw new IllegalArgumentException("Member not found: " + memberId);

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                // 1. reduce stock only if a copy is available
                String stockSql = "UPDATE book SET copies = copies - 1 WHERE book_id = ? AND copies > 0";
                try (PreparedStatement ps = con.prepareStatement(stockSql)) {
                    ps.setInt(1, bookId);
                    if (ps.executeUpdate() == 0)
                        throw new IllegalStateException("Book not available (no copies or invalid book ID)");
                }

                // 2. create the issue record
                String issueSql = "INSERT INTO issue (member_id, book_id, issue_date, due_date) "
                        + "VALUES (?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL ? DAY))";
                int issueId;
                try (PreparedStatement ps = con.prepareStatement(issueSql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, memberId);
                    ps.setInt(2, bookId);
                    ps.setInt(3, LOAN_DAYS);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        keys.next();
                        issueId = keys.getInt(1);
                    }
                }
                con.commit();
                return issueId;
            } catch (Exception e) {
                con.rollback();
                throw e;
            }
        }
    }

    // Returns the fine amount
    public int returnBook(int issueId) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                int bookId;
                LocalDate due;
                String findSql = "SELECT book_id, due_date, return_date FROM issue WHERE issue_id = ?";
                try (PreparedStatement ps = con.prepareStatement(findSql)) {
                    ps.setInt(1, issueId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next())
                            throw new IllegalArgumentException("Issue ID not found: " + issueId);
                        if (rs.getDate("return_date") != null)
                            throw new IllegalStateException("Book already returned");
                        bookId = rs.getInt("book_id");
                        due = rs.getDate("due_date").toLocalDate();
                    }
                }

                // fine = days late x rate (0 if on time)
                long daysLate = ChronoUnit.DAYS.between(due, LocalDate.now());
                int fine = daysLate > 0 ? (int) (daysLate * FINE_PER_DAY) : 0;

                try (PreparedStatement ps = con.prepareStatement(
                        "UPDATE issue SET return_date = CURDATE(), fine = ? WHERE issue_id = ?")) {
                    ps.setInt(1, fine);
                    ps.setInt(2, issueId);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement(
                        "UPDATE book SET copies = copies + 1 WHERE book_id = ?")) {
                    ps.setInt(1, bookId);
                    ps.executeUpdate();
                }
                con.commit();
                return fine;
            } catch (Exception e) {
                con.rollback();
                throw e;
            }
        }
    }
}