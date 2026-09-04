/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.icetask3;

/**
 *
 * @author emeris
 */
public class Motorcycle extends Vehicle {
     private boolean hasSidecar;

    public Motorcycle(String brand, String model, int year, boolean hasSidecar) {
        super(brand, model, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void StartEngine() {
        System.out.println("Motorcycle engine started.");
    }

    @Override
    public void StopEngine() {
        System.out.println("Motorcycle engine stopped.");
    }

    @Override
    public void Moving() {
        System.out.println("Motorcycle is moving.");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Has sidecar: " + hasSidecar);
    }
}