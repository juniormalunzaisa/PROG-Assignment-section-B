/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part2;

/**
 *
 * @author RC_Student_lab
 */
 public class DiscountedProduct extends Product {
    private final double discountRate;

    // Constructor
    public DiscountedProduct(String id, String name, double price, double discountRate) {
        super(id, name, price);
        this.discountRate = discountRate;
    }

    // Getter
    public double getDiscountRate() { return discountRate; }

    // Override method to include discount info
    @Override
    public void displayInfo() {
        double discountedPrice = getPrice() * (1 - discountRate / 100);
        System.out.printf("ID: %s | Name: %-15s | Original: R%.2f | Discount: %.1f%% | Final: R%.2f%n",
                getId(), getName(), getPrice(), discountRate, discountedPrice);
    }
}

