package dao;

import db.DBConnection;
import model.Category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

// CategoryDAO: the only class that runs SQL for the categories table.
public class CategoryDAO {

    // Saves a new category and puts the new id into the object.
    public void addCategory(Category c) throws SQLException {
        String sql = "INSERT INTO categories (user_id, name, type) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, c.getUserId());
            ps.setString(2, c.getName());
            ps.setString(3, c.getType());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    c.setCategoryId(keys.getInt(1));
                }
            }
        }
    }

    // Duplicate check (UC-4): same user, same name, same type
    public boolean exists(int userId, String name, String type) throws SQLException {
        String sql = "SELECT 1 FROM categories WHERE user_id = ? AND name = ? AND type = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, name);
            ps.setString(3, type);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // All categories of one user (for the drop-down and the category list)
    public List<Category> getByUser(int userId) throws SQLException {
        String sql = "SELECT category_id, user_id, name, type FROM categories "
                   + "WHERE user_id = ? ORDER BY name";
        List<Category> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Category(rs.getInt("category_id"), rs.getInt("user_id"),
                                          rs.getString("name"), rs.getString("type")));
                }
            }
        }
        return list;
    }
}
