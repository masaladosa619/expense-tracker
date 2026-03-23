package com.expense.expense_tracker.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.expense.expense_tracker.model.Expense;

@Repository
public class ExpenseDAO {

    private JdbcTemplate Template;

    @Autowired
    public void setTemplate(JdbcTemplate template) {
        Template = template;
    }

    public void save(Expense expense) {
        String sql = "INSERT INTO EXPENSES(amount,description,date,category_id) values (?,?,?,?)";
        int update = Template.update(sql, expense.getAmount(), expense.getDescription(), expense.getDate(),
                expense.getCategoryId());
        System.out.println(update + "rows affected");
    }

    public List<Expense> fetch() {
        String sql = "SELECT * FROM EXPENSES";
        org.springframework.jdbc.core.RowMapper<Expense> mapper = new org.springframework.jdbc.core.RowMapper<Expense>() {
            @Override
            public Expense mapRow(ResultSet rs, int rowNum) throws SQLException {
                Expense e = new Expense();
                e.setId(rs.getInt("id"));
                e.setAmount(rs.getDouble("amount"));
                e.setDescription(rs.getString("description"));
                e.setDate(rs.getDate("date").toLocalDate());
                e.setCategoryId(rs.getInt("category_id"));
                return e;
            }
        };
        List<Expense> list = Template.query(sql, mapper);
        return list;
    }

    public double Totalexpense() {
        String sql = "SELECT SUM(amount) FROM EXPENSES";
        double ans = Template.queryForObject(sql, Double.class);
        return ans;
    }

    public Map<Integer, Double> category_spending() {
        String sql = "SELECT CATEGORY_ID ,SUM(amount) AS TOTAL FROM EXPENSES GROUP BY CATEGORY_ID";

        Map<Integer, Double> map = new HashMap<>();
        RowMapper<Void> mapper = new RowMapper<Void>() {

            @Override
            public Void mapRow(ResultSet rs, int rowNum) throws SQLException {
                int getint = rs.getInt("category_id");
                double getDouble = rs.getDouble("total");

                map.put(getint, getDouble);
                return null;
            }
        };
        Template.query(sql, mapper);
        return map;
    }

    public Map<Integer, Double> maxSpendcategory() {
        String sql = "SELECT CATEGORY_ID ,SUM(amount) AS TOTAL FROM EXPENSES GROUP BY CATEGORY_ID ORDER BY TOTAL DESC LIMIT 1";

        Map<Integer, Double> map = new HashMap<>();
        RowMapper<Void> mapper = new RowMapper<Void>() {

            @Override
            public Void mapRow(ResultSet rs, int rowNum) throws SQLException {
                int getint = rs.getInt("category_id");
                double getDouble = rs.getDouble("total");

                map.put(getint, getDouble);
                return null;
            }
        };
        Template.query(sql, mapper);
        return map;

    }

    public void updateExpense(Expense expense) {
        String sql = "UPDATE EXPENSES SET amount=?, description=?, date=?, category_id=? WHERE id=?";
        int update = Template.update(sql, expense.getAmount(), expense.getDescription(), expense.getDate(),
                expense.getCategoryId(), expense.getId());
        System.out.println(update + " rows updated");
    }

    public void deleteExpense(int id) {
        String sql = "DELETE FROM EXPENSES WHERE id=?";
        int update = Template.update(sql, id);
        System.out.println(update + " rows deleted");
    }

    public List<Expense> lastFiveTransactions() {
        String sql = "SELECT * FROM EXPENSES ORDER BY date DESC LIMIT 5";
        RowMapper<Expense> mapper = new RowMapper<Expense>() {
            @Override
            public Expense mapRow(ResultSet rs, int rowNum) throws SQLException {
                Expense e = new Expense();
                e.setId(rs.getInt("id"));
                e.setAmount(rs.getDouble("amount"));
                e.setDescription(rs.getString("description"));
                e.setDate(rs.getDate("date").toLocalDate());
                e.setCategoryId(rs.getInt("category_id"));
                return e;
            }
        };
        List<Expense> list = Template.query(sql, mapper);
        return list;
    }

    public List<Expense> topThreeExpenses() {
        String sql = "SELECT * FROM EXPENSES ORDER BY amount DESC LIMIT 3";
        RowMapper<Expense> mapper = new RowMapper<Expense>() {
            @Override
            public Expense mapRow(ResultSet rs, int rowNum) throws SQLException {
                Expense e = new Expense();
                e.setId(rs.getInt("id"));
                e.setAmount(rs.getDouble("amount"));
                e.setDescription(rs.getString("description"));
                e.setDate(rs.getDate("date").toLocalDate());
                e.setCategoryId(rs.getInt("category_id"));
                return e;
            }
        };
        List<Expense> list = Template.query(sql, mapper);
        return list;
    }

    public Map<Integer, Double> monthlyTotal() {
        String sql = "SELECT EXTRACT(MONTH FROM date) AS month, SUM(amount) AS total FROM EXPENSES GROUP BY month ORDER BY month";
        Map<Integer, Double> map = new HashMap<>();
        RowMapper<Void> mapper = new RowMapper<Void>() {
            @Override
            public Void mapRow(ResultSet rs, int rowNum) throws SQLException {
                int month = rs.getInt("month");
                double total = rs.getDouble("total");
                map.put(month, total);
                return null;
            }
        };
        Template.query(sql, mapper);
        return map;
    }

    public String checkBudget(double budget) {
        double total = Totalexpense();
        if (total > budget) {
            return "Budget exceeded! Total: " + total + ", Budget: " + budget;
        } else {
            return "Within budget. Total: " + total + ", Budget: " + budget;
        }
    }

}
