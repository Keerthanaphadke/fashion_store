package com.fashionstore.dao;

import com.fashionstore.model.Order;
import com.fashionstore.model.OrderItem;
import com.fashionstore.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {
    public int createOrder(Order order) {
        String sql = "INSERT INTO orders (user_id, total_amount, payment_method, delivery_name, delivery_phone, delivery_address, delivery_city, delivery_state, delivery_pincode, order_date) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, CURDATE())";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getUserId());
            ps.setBigDecimal(2, order.getTotalAmount());
            ps.setString(3, order.getPaymentMethod());
            ps.setString(4, order.getDeliveryName());
            ps.setString(5, order.getDeliveryPhone());
            ps.setString(6, order.getDeliveryAddress());
            ps.setString(7, order.getDeliveryCity());
            ps.setString(8, order.getDeliveryState());
            ps.setString(9, order.getDeliveryPincode());
            
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public void addOrderItem(OrderItem item) {
        String sql = "INSERT INTO order_items (order_id, variant_id, quantity, price) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getVariantId());
            ps.setInt(3, item.getQuantity());
            ps.setBigDecimal(4, item.getPrice());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Order> getOrdersByUser(int userId) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE user_id = ? ORDER BY ordered_at DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Order o = new Order();
                    o.setOrderId(rs.getInt("order_id"));
                    o.setUserId(rs.getInt("user_id"));
                    o.setTotalAmount(rs.getBigDecimal("total_amount"));
                    o.setPaymentMethod(rs.getString("payment_method"));
                    o.setOrderStatus(rs.getString("order_status"));
                    o.setDeliveryName(rs.getString("delivery_name"));
                    o.setDeliveryAddress(rs.getString("delivery_address"));
                    o.setOrderedAt(rs.getTimestamp("ordered_at"));
                    
                    // Simple calculation: Order Date + 5 Days
                    Timestamp orderTime = o.getOrderedAt();
                    java.util.Calendar cal = java.util.Calendar.getInstance();
                    cal.setTimeInMillis(orderTime.getTime());
                    cal.add(java.util.Calendar.DAY_OF_MONTH, 5);
                    o.setExpectedDelivery(new java.text.SimpleDateFormat("dd MMM yyyy").format(cal.getTime()));
                    
                    orders.add(o);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
}
