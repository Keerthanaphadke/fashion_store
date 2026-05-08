package com.fashionstore.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    private ProductDAO productDAO = new ProductDAO();
    private ObjectMapper objectMapper = new ObjectMapper();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String categoryIdStr = request.getParameter("categoryId");
        String productIdStr = request.getParameter("productId");
        String searchQuery = request.getParameter("search");
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (productIdStr != null) {
            int productId = Integer.parseInt(productIdStr);
            Product product = productDAO.getProductById(productId);
            objectMapper.writeValue(response.getWriter(), product);
        } else if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            List<Product> products = productDAO.searchProducts(searchQuery);
            objectMapper.writeValue(response.getWriter(), products);
        } else if (categoryIdStr != null) {
            int categoryId = Integer.parseInt(categoryIdStr);
            List<Product> products = productDAO.getProductsByCategory(categoryId);
            objectMapper.writeValue(response.getWriter(), products);
        } else {
            List<Product> products = productDAO.getAllProducts();
            objectMapper.writeValue(response.getWriter(), products);
        }
    }
}
