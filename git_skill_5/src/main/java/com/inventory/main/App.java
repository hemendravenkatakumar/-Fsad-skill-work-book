package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {
    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 1200, 50);
        
        System.out.println("Saving products...");
        dao.saveProduct(p1);
        dao.saveProduct(p2);

        System.out.println("Products in database:");
        dao.getAllProducts().forEach(p -> System.out.println("ID: " + p.getId() + ", Name: " + p.getName() + ", Price: " + p.getPrice()));

        System.out.println("\nUpdating Product ID 1...");
        dao.updateProduct(1, 72000, 8);
        
        System.out.println("Deleting Product ID 2...");
        dao.deleteProduct(2);

        System.out.println("\nFinal Product List:");
        dao.getAllProducts().forEach(p -> System.out.println("ID: " + p.getId() + ", Name: " + p.getName() + ", Price: " + p.getPrice()));
    }
}
