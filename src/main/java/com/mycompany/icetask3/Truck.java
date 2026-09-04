/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.icetask3;

/**
 *
 * @author emeris
 */
public class Truck extends Vehicle {
private double loadCapacity;
    
    public Truck(String brand, String model, int year, double loadCapacity) {
        super(brand, model, year);
        this.loadCapacity = loadCapacity;
    }
     @Override
    public void StartEngine() {
        System.out.println("Truck engine started.");
    }

    @Override
    public void StopEngine() {
        System.out.println("Truck engine stopped.");
    }

    @Override
    public void Moving() {
        System.out.println("Truck is moving.");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Load capacity: " + loadCapacity + " tons");
    }
}