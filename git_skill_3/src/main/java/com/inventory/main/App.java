package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT
        // Corrected constructor order: (String name, Double price, Integer quantity, String description)
        Product p1 = new Product("Laptop", 75000.0, 10, "Gaming Laptop");
        Product p2 = new Product("Mouse", 1200.0, 50, "Wireless Mouse");

        System.out.println("Saving products...");
        dao.saveProduct(p1);
        dao.saveProduct(p2);

        // READ
        Product fetched = dao.getProduct(1L);
        if (fetched != null) {
            System.out.println("Product Found: " + fetched.getName());
        }

        // UPDATE
        System.out.println("Updating Product ID 1...");
        dao.updateProduct(1L, 72000.0, 8);

        // DELETE
        System.out.println("Deleting Product ID 2...");
        dao.deleteProduct(2L);

        System.out.println("Operations Completed Successfully");
    }
}