/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algorithms_ca1_2025181;

import java.time.LocalDateTime;
import java.util.Date;

/**
 *
 * @author Khongorzul
 */
public class FastFood {         // Class for a fast food
    // Fields to restaurant food's name, weight, and best before date
    private String name;
    private int weight;
    private Date bestBeforeDate;
    private LocalDateTime placedAt;  
    
    // Constructor to create a new food
    public FastFood(String name, int weight, Date bestBeforeDate) {
        this.name = name; // Set the name
        this.weight = weight; // Set the weight
        this.bestBeforeDate = bestBeforeDate; // Set the best before date
        this.placedAt = LocalDateTime.now();
    }
    
    // Get the food's name
    public String getName() { return name; }

    // Get the food's weight
    public double getWeight() { return weight; }

    // Get the best before date
    public Date getBestBeforeDate() { return bestBeforeDate; }
    
    public LocalDateTime getPlacedAt() { return placedAt; }
    
    // Return food info as a string
    public String toString() {
        return "Name: " + name + "  Weight: " + weight + "gr  Best Before: " + bestBeforeDate;
    }
}
