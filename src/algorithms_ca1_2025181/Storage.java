/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algorithms_ca1_2025181;

import java.util.LinkedList;     

/**
 *
 * @author Khongorzul
 */
public class Storage implements StorageInterface {    // Class that acts like an storage and restaurant foods using FIFO (first-in, first-out)
    private final LinkedList<FastFood> storage;    // LinkedList to restaurant foods
    private final int MAX_CAPACITY = 8;      // Maximum number of foods in the storage

    // Constructor to initialize the storage
    public Storage() {
        storage = new LinkedList<>();
    }
    
    // Check if the storage is empty
    @Override
    public boolean isEmpty() {
        return storage.isEmpty();
    }

    // Return the number of foods in the storage
    @Override
    public int size() {
        return storage.size();
    }
    
    // Return the first food in the storage without removing it
    @Override
    public Object frontElement() {
        if (!storage.isEmpty()) {
            return storage.getFirst(); // Get first food
        }
        return null; // Storage is empty
    }
    
    // Add a new food to the storage if there's space
    @Override
    public void enqueue(Object element) {
        if (storage.size() < MAX_CAPACITY) {
            storage.addLast((FastFood) element); // Add to the end of the queue
        }
    }
    
    // Remove and return the first food from the storage
    public Object dequeue() {
        if (!storage.isEmpty()) {
            return storage.removeFirst(); // Remove first food
        }
        return null; // Storage is empty
    }
    
    @Override
    public String displayAll() {
    if (storage.isEmpty()) return "No items.\n";
    StringBuilder sb = new StringBuilder();
    int i = 1;
    for (FastFood f : storage) {
        sb.append(i++).append(". ").append(f.toString()).append("\n");
        }
        return sb.toString();
    }

        @Override
        public FastFood searchByName(String name) {
        for (FastFood f : storage) {
            if (f.getName().equalsIgnoreCase(name)) return f;
        }
        return null;
    }
    
}
