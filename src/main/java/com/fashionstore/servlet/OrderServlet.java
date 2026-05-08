package com.fashionstore.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.OrderDAO;
import com.fashionstore.model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/orders")
public class OrderServlet extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAO();
    private CartDAO cartDAO = new CartDAO();
    private ObjectMapper objectMapper = new ObjectMapper();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        User user = (User) session.getAttribute("user");
        String orderIdStr = request.getParameter("orderId");
        
        response.setContentType("application/json");
        
        if (orderIdStr != null) {
            int orderId = Integer.parseInt(orderIdStr);
            Order order = orderDAO.getOrderById(orderId);
            if (order != null && order.getUserId() == user.getUserId()) {
                objectMapper.writeValue(response.getWriter(), order);
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }
        } else {
            List<Order> orders = orderDAO.getOrdersByUser(user.getUserId());
            objectMapper.writeValue(response.getWriter(), orders);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        User user = (User) session.getAttribute("user");
        int cartId = cartDAO.getOrCreateCart(user.getUserId());
        List<CartItem> cartItems = cartDAO.getCartItems(cartId);

        if (cartItems.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        BigDecimal totalAmount = BigDecimal.ZERO;
        for (CartItem item : cartItems) {
            totalAmount = totalAmount.add(item.getPrice().multiply(new BigDecimal(item.getQuantity())));
        }
        totalAmount = totalAmount.add(new BigDecimal("99")); // Adding convenience fee

        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setTotalAmount(totalAmount);
        order.setPaymentMethod(request.getParameter("paymentMethod"));
        order.setDeliveryName(request.getParameter("name"));
        order.setDeliveryPhone(request.getParameter("phone"));
        order.setDeliveryAddress(request.getParameter("address"));
        order.setDeliveryCity(request.getParameter("city"));
        order.setDeliveryState(request.getParameter("state"));
        order.setDeliveryPincode(request.getParameter("pincode"));

        int orderId = orderDAO.createOrder(order);
        if (orderId != -1) {
            for (CartItem ci : cartItems) {
                OrderItem oi = new OrderItem();
                oi.setOrderId(orderId);
                oi.setVariantId(ci.getVariantId());
                oi.setQuantity(ci.getQuantity());
                oi.setPrice(ci.getPrice());
                orderDAO.addOrderItem(oi);
            }
            cartDAO.clearCart(cartId);
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write(String.valueOf(orderId));
        } else {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
