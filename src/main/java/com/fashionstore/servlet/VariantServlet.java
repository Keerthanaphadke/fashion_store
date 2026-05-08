package com.fashionstore.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.model.ProductVariant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/variants")
public class VariantServlet extends HttpServlet {
    private ProductDAO productDAO = new ProductDAO();
    private ObjectMapper objectMapper = new ObjectMapper();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String productIdStr = request.getParameter("productId");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (productIdStr != null) {
            int productId = Integer.parseInt(productIdStr);
            List<ProductVariant> variants = productDAO.getVariantsByProductId(productId);
            objectMapper.writeValue(response.getWriter(), variants);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
