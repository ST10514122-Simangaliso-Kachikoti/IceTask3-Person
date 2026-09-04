/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.icetask3;

/**
 *
 * @author emeris
 */
public class Car extends Vehicle {
    private int numberOfDoors;
    
    public Car(String brand, String model, int year, int numberOfDoors) {
        super(brand,model,year);
        this.numberOfDoors = numberOfDoors;
    }
    @Override
    public void StartEngine() {
        System.out.println("Car engine started.");
    }
    
    @Override
    public void StopEngine() {
        System.out.println("Car engine stopped.");
    }
    
    @Override
    public void Moving() {
        System.out.println("Car is moving.");
    }
    
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number of doors: " + numberOfDoors);
    }
}