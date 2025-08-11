package data;

import model.Customer;
import java.sql.*;
import java.util.*;

public class CustomerData {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/zoho_crud";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASS = "Mathu@27";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
    }

    public static void addCustomer(Customer c) {
        try (Connection con = getConnection()) {
            //PreparedStatement ps = con.prepareStatement("INSERT INTO customers (name, email, phone) VALUES (?, ?, ?)");
            PreparedStatement ps = con.prepareStatement("INSERT INTO customers (name, email, phone) VALUES (?, ?, ?)");
            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getPhone());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Customer> getAllCustomers() {
        List<Customer> list = new ArrayList<>();
        try (Connection con = getConnection()) {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM customers");
            while (rs.next()) {
                list.add(new Customer(rs.getInt("id"), rs.getString("name"),
                        rs.getString("email"), rs.getString("phone")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static Customer getCustomerById(int id) {
        Customer c = null;
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM customers WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c = new Customer(rs.getInt("id"), rs.getString("name"),
                        rs.getString("email"), rs.getString("phone"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
    }

    public static void updateCustomer(Customer c) {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE customers SET name=?, email=?, phone=? WHERE id=?");
            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getPhone());
            ps.setInt(4, c.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteCustomer(int id) {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM customers WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
