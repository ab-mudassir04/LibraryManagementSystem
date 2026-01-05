package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import db.DBConnection;

public class TransactionDAO {

    public boolean borrowBook(int bookId, int userId) throws Exception {
        String sqlBorrow = "INSERT INTO transactions(book_id, user_id, borrow_date) VALUES (?, ?, CURDATE())";
        BookDAO bookDAO = new BookDAO();

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            if (!bookDAO.updateQuantity(bookId, -1)) {
                return false;
            }
            try (PreparedStatement ps = con.prepareStatement(sqlBorrow)) {
                ps.setInt(1, bookId);
                ps.setInt(2, userId);
                ps.executeUpdate();
            }
            con.commit();
            return true;
        } catch (Exception e) {
            throw e;
        }
    }

    public boolean returnBook(int bookId) throws Exception {
        String sqlReturn = "UPDATE transactions SET return_date = CURDATE() WHERE book_id=? AND return_date IS NULL";
        BookDAO bookDAO = new BookDAO();

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            if (!bookDAO.updateQuantity(bookId, 1)) return false;
            try (PreparedStatement ps = con.prepareStatement(sqlReturn)) {
                ps.setInt(1, bookId);
                ps.executeUpdate();
            }
            con.commit();
            return true;
        }
    }
}
