package org.example.bms;

import org.springframework.jdbc.core.JdbcTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CustomerDAO {

    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void addCustomer(Customer c) {
        String sql = "INSERT INTO customer VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, c.getCustomerId(), c.getCustomerName(),
                c.getAccountNumber(), c.getBalance());
    }

    public boolean deposit(String accNo, double amount) {
        try {
            String sql = "UPDATE customer SET balance = balance + ? WHERE accountNumber=?";
            int rows = jdbcTemplate.update(sql, amount, accNo);

            if (rows > 0) {
                System.out.println("Deposit successful");
                return true;
            } else {
                System.out.println("Account not found");
                return false;
            }

        } catch (Exception e) {
            System.out.println("Error during deposit: " + e.getMessage());
            return false;
        }
    }

    public boolean withdraw(String accNo, double amount) {
        try {
            String checkSql = "SELECT balance FROM customer WHERE accountNumber=?";
            Double balance = jdbcTemplate.queryForObject(checkSql, Double.class, accNo);

            if (balance == null) {
                System.out.println("Account not found");
                return false;
            }

            if (balance < amount) {
                System.out.println("Insufficient balance");
                return false;
            }

            String sql = "UPDATE customer SET balance = balance - ? WHERE accountNumber=?";
            jdbcTemplate.update(sql, amount, accNo);

            System.out.println("Withdrawal successful");
            return true;

        } catch (Exception e) {
            System.out.println("Error during withdrawal: " + e.getMessage());
            return false;
        }
    }

    public List<Map<String, Object>> getAllCustomers() {
        try {
            return jdbcTemplate.queryForList("SELECT * FROM customer");
        } catch (Exception e) {
            System.out.println("Error fetching customers: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public Map<String, Object> getCustomer(String accNo) {
        try {
            String sql = "SELECT * FROM customer WHERE accountNumber=?";
            return jdbcTemplate.queryForMap(sql, accNo);
        } catch (Exception e) {
            System.out.println("Customer not found");
            return null;
        }
    }
}
