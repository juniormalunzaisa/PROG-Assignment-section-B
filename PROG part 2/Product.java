/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part2;

/**
 *
 * @author RC_Student_lab
 */
public class Product { 
    private final String id;
    private final String name;
    private final double price;

    // Constructor
    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    // Method to display product info
    public void displayInfo() {
        System.out.printf("ID: %s | Name: %-15s | Price: R%.2f%n", id, name, price);
    }
}
