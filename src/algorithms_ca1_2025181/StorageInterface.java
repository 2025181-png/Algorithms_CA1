/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package algorithms_ca1_2025181;

/**
 *
 * @author Khongorzul
 */
public interface StorageInterface {
    // Check if the storage is empty
    public boolean isEmpty();

    // Get the number of foods in the storage
    public int size();

    // View the first food without removing it
    public Object frontElement();

    // Add a food to the storage
    public void enqueue(Object element);

    // Remove and return the first food from the storage
    public Object dequeue();
    
    // Return all elements as a single string
    public String displayAll();
    
    // Search by name. Object if found, null otherwise
    public FastFood searchByName(String name);
}
