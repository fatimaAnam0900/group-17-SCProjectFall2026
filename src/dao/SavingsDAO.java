package dao;

import db.DBConnection;
import model.SavingsGoal;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

// SavingsDAO: the only class that runs SQL for the savings_goals table.
public class SavingsDAO {

    // Saves a new goal and puts the new id into the object.
    public void addGoal(SavingsGoal g) throws SQLException {
        String sql = "INSERT INTO savings_goals "
                   + "(user_id, goal_name, target_amount, target_date, saved_amount) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, g.getUserId());
            ps.setString(2, g.getGoalName());
            ps.setBigDecimal(3, g.getTargetAmount());
            ps.setDate(4, Date.valueOf(g.getTargetDate()));
            ps.setBigDecimal(5, g.getSavedAmount());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    g.setGoalId(keys.getInt(1));
                }
            }
        }
    }

    // All goals of one user, earliest target date first
    public List<SavingsGoal> getByUser(int userId) throws SQLException {
        String sql = "SELECT goal_id, user_id, goal_name, target_amount, target_date, saved_amount "
                   + "FROM savings_goals WHERE user_id = ? ORDER BY target_date";
        List<SavingsGoal> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new SavingsGoal(
                        rs.getInt("goal_id"),
                        rs.getInt("user_id"),
                        rs.getString("goal_name"),
                        rs.getBigDecimal("target_amount"),
                        rs.getDate("target_date").toLocalDate(),
                        rs.getBigDecimal("saved_amount")));
                }
            }
        }
        return list;
    }

    public boolean updateGoal(SavingsGoal goal) throws SQLException {
        String sql = "UPDATE savings_goals "
                   + "SET goal_name = ?, target_amount = ?, target_date = ?, saved_amount = ? "
                   + "WHERE goal_id = ? AND user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, goal.getGoalName());
            ps.setBigDecimal(2, goal.getTargetAmount());
            ps.setDate(3, Date.valueOf(goal.getTargetDate()));
            ps.setBigDecimal(4, goal.getSavedAmount());
            ps.setInt(5, goal.getGoalId());
            ps.setInt(6, goal.getUserId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteGoal(int userId, int goalId) throws SQLException {
        String sql = "DELETE FROM savings_goals WHERE goal_id = ? AND user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, goalId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        }
    }
}
