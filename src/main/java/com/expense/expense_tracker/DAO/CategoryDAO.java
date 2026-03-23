package com.expense.expense_tracker.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.expense.expense_tracker.model.Category;

@Repository
public class CategoryDAO {

    private JdbcTemplate Template;

    @Autowired
    public void setTemplate(JdbcTemplate template) {
        Template = template;
    }

    public void addCategory(String name) {
        String sql = "INSERT INTO CATEGORIES(name) VALUES (?)";
        int update = Template.update(sql, name);
        System.out.println(update + " category added");
    }

    public List<Category> getAllCategories() {
        String sql = "SELECT * FROM CATEGORIES";
        RowMapper<Category> mapper = new RowMapper<Category>() {
            @Override
            public Category mapRow(ResultSet rs, int rowNum) throws SQLException {
                Category c = new Category();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                return c;
            }
        };
        List<Category> list = Template.query(sql, mapper);
        return list;
    }
}
