import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
}
