package com.craft.aiqa.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DatabaseContextService {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseContextService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String loadOrderData() {
        String sql = "SELECT c.id AS customer_id, c.name AS customer_name, c.email, "
                + "o.id AS order_id, o.product_name "
                + "FROM customer c LEFT JOIN orders o ON o.customer_id = c.id "
                + "ORDER BY c.id, o.id LIMIT 500";

        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
        if (rows.isEmpty()) {
            return "No customer or order records were found in the database.";
        }

        StringBuilder context = new StringBuilder();
        for (Map<String, Object> row : rows) {
            context.append("Customer ID: ").append(row.get("customer_id"))
                    .append("; Name: ").append(row.get("customer_name"))
                    .append("; Email: ").append(row.get("email"))
                    .append("; Order ID: ").append(row.get("order_id"))
                    .append("; Product: ").append(row.get("product_name"))
                    .append(System.lineSeparator());
        }
        return context.toString();
    }
}
