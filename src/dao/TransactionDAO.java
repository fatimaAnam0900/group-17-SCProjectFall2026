package dao;

import db.DBConnection;
import model.ReportSummary;
import model.Transaction;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// TransactionDAO: the only class that runs SQL for the transactions table.
public class TransactionDAO {

    // Saves a new transaction and puts the new id into the object.
    public void addTransaction(Transaction t) throws SQLException {
        String sql = "INSERT INTO transactions "
                   + "(user_id, category_id, transaction_type, amount, transaction_date, description) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, t.getUserId());
            ps.setInt(2, t.getCategoryId());
            ps.setString(3, t.getType());
            ps.setBigDecimal(4, t.getAmount());
            ps.setDate(5, Date.valueOf(t.getDate()));
            ps.setString(6, t.getDescription());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    t.setTransactionId(keys.getInt(1));
                }
            }
        }
    }

    // All transactions of one user, newest first.
    // JOIN gives us the category name for display.
    public List<Transaction> getByUser(int userId) throws SQLException {
        String sql = "SELECT t.transaction_id, t.user_id, t.category_id, t.transaction_type, "
                   + "t.amount, c.name AS category_name, t.transaction_date, t.description "
                   + "FROM transactions t "
                   + "JOIN categories c ON t.category_id = c.category_id "
                   + "WHERE t.user_id = ? "
                   + "ORDER BY t.transaction_date DESC, t.transaction_id DESC";
        List<Transaction> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Transaction(
                        rs.getInt("transaction_id"),
                        rs.getInt("user_id"),
                        rs.getInt("category_id"),
                        rs.getString("transaction_type"),
                        rs.getBigDecimal("amount"),
                        rs.getString("category_name"),
                        rs.getDate("transaction_date").toLocalDate(),
                        rs.getString("description")));
                }
            }
        }
        return list;
    }

    public Transaction findById(int userId, int transactionId) throws SQLException {
        String sql = "SELECT t.transaction_id, t.user_id, t.category_id, t.transaction_type, "
                   + "t.amount, c.name AS category_name, t.transaction_date, t.description "
                   + "FROM transactions t "
                   + "JOIN categories c ON t.category_id = c.category_id "
                   + "WHERE t.user_id = ? AND t.transaction_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, transactionId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new Transaction(
                    rs.getInt("transaction_id"),
                    rs.getInt("user_id"),
                    rs.getInt("category_id"),
                    rs.getString("transaction_type"),
                    rs.getBigDecimal("amount"),
                    rs.getString("category_name"),
                    rs.getDate("transaction_date").toLocalDate(),
                    rs.getString("description"));
            }
        }
    }

    public boolean updateTransaction(Transaction t) throws SQLException {
        String sql = "UPDATE transactions "
                   + "SET category_id = ?, transaction_type = ?, amount = ?, transaction_date = ?, description = ? "
                   + "WHERE user_id = ? AND transaction_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, t.getCategoryId());
            ps.setString(2, t.getType());
            ps.setBigDecimal(3, t.getAmount());
            ps.setDate(4, Date.valueOf(t.getDate()));
            ps.setString(5, t.getDescription());
            ps.setInt(6, t.getUserId());
            ps.setInt(7, t.getTransactionId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean deleteTransaction(int userId, int transactionId) throws SQLException {
        String sql = "DELETE FROM transactions WHERE user_id = ? AND transaction_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, transactionId);
            return ps.executeUpdate() == 1;
        }
    }

    public ReportSummary reportForPeriod(int userId, LocalDate start, LocalDate end) throws SQLException {
        String sql = "SELECT COALESCE(SUM(CASE WHEN transaction_type='Income' THEN amount ELSE 0 END), 0) AS income, "
                   + "COALESCE(SUM(CASE WHEN transaction_type='Expense' THEN amount ELSE 0 END), 0) AS expense, "
                   + "COUNT(*) AS total "
                   + "FROM transactions WHERE user_id = ? AND transaction_date BETWEEN ? AND ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setDate(2, Date.valueOf(start));
            ps.setDate(3, Date.valueOf(end));
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return new ReportSummary(
                    rs.getInt("total") > 0,
                    rs.getBigDecimal("income"),
                    rs.getBigDecimal("expense"));
            }
        }
    }
}
