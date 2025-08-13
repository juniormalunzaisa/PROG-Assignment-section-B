/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part2;

import java.util.ArrayList;

/**
 *
 * @author RC_Student_lab
 */
public class InventorySystem {
    private final ArrayList<Product> products;

    // Constructor
    public InventorySystem() {
        products = new ArrayList<>();
        initializeInventory();
    }

    // Initialize with sample data
    private void initializeInventory() {
        products.add(new Product("P100", "Notebook", 2.50));
        products.add(new Product("P101", "Pen", 1.20));
        products.add(new DiscountedProduct("P102", "Backpack", 25.00, 15));
        products.add(new DiscountedProduct("P103", "Textbook", 45.00, 10));
    }

    // Method to generate report
    public void generateInventoryReport() {
        System.out.println("======== INVENTORY REPORT ========");
        System.out.println("ID   | Product Name    | Price Details");
        System.out.println("----------------------------------");

        for (Product product : products) {
            product.displayInfo();
        }

        System.out.println("\nTotal Products: " + products.size());
        System.out.println("=================================");
    }
}

    

