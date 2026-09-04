/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask3;
import java.util.Scanner;

/**
 *
 * @author emeris
 */
public class Icetask3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Car 1
        System.out.println("Enter details for Car 1:");
        System.out.print("Brand: ");
        String carBrand1 = input.nextLine();

        System.out.print("Model: ");
        String carModel1 = input.nextLine();

        System.out.print("Year: ");
        int carYear1 = input.nextInt();

        System.out.print("Number of doors: ");
        int doors1 = input.nextInt();
        input.nextLine();

        Car car1 = new Car(carBrand1, carModel1, carYear1, doors1);

        // Car 2
        System.out.println("\nEnter details for Car 2:");
        System.out.print("Brand: ");
        String carBrand2 = input.nextLine();

        System.out.print("Model: ");
        String carModel2 = input.nextLine();

        System.out.print("Year: ");
        int carYear2 = input.nextInt();

        System.out.print("Number of doors: ");
        int doors2 = input.nextInt();
        input.nextLine();

        Car car2 = new Car(carBrand2, carModel2, carYear2, doors2);

        // Motorcycle 1
        System.out.println("\nEnter details for Motorcycle 1:");
        System.out.print("Brand: ");
        String bikeBrand1 = input.nextLine();

        System.out.print("Model: ");
        String bikeModel1 = input.nextLine();

        System.out.print("Year: ");
        int bikeYear1 = input.nextInt();

        System.out.print("Has sidecar (true/false): ");
        boolean sidecar1 = input.nextBoolean();
        input.nextLine();

        Motorcycle motorcycle1 =
                new Motorcycle(bikeBrand1, bikeModel1, bikeYear1, sidecar1);

        // Motorcycle 2
        System.out.println("\nEnter details for Motorcycle 2:");
        System.out.print("Brand: ");
        String bikeBrand2 = input.nextLine();

        System.out.print("Model: ");
        String bikeModel2 = input.nextLine();

        System.out.print("Year: ");
        int bikeYear2 = input.nextInt();

        System.out.print("Has sidecar (true/false): ");
        boolean sidecar2 = input.nextBoolean();
        input.nextLine();

        Motorcycle motorcycle2 =
                new Motorcycle(bikeBrand2, bikeModel2, bikeYear2, sidecar2);

        // Truck 1
        System.out.println("\nEnter details for Truck 1:");
        System.out.print("Brand: ");
        String truckBrand1 = input.nextLine();

        System.out.print("Model: ");
        String truckModel1 = input.nextLine();

        System.out.print("Year: ");
        int truckYear1 = input.nextInt();

        System.out.print("Load capacity (tons): ");
        double capacity1 = input.nextDouble();
        input.nextLine();

        Truck truck1 = new Truck(truckBrand1, truckModel1, truckYear1, capacity1);

        // Truck 2
        System.out.println("\nEnter details for Truck 2:");
        System.out.print("Brand: ");
        String truckBrand2 = input.nextLine();

        System.out.print("Model: ");
        String truckModel2 = input.nextLine();

        System.out.print("Year: ");
        int truckYear2 = input.nextInt();

        System.out.print("Load capacity (tons): ");
        double capacity2 = input.nextDouble();

        Truck truck2 =
                new Truck(truckBrand2, truckModel2, truckYear2, capacity2);

        // Display all vehicles
        System.out.println("\n========== VEHICLE DETAILS ==========");

        System.out.println("\n--- Car 1 ---");
        car1.displayDetails();
        car1.StartEngine();
        car1.Moving();
        car1.StopEngine();

        System.out.println("\n--- Car 2 ---");
        car2.displayDetails();
        car2.StartEngine();
        car2.Moving();
        car2.StopEngine();

        System.out.println("\n--- Motorcycle 1 ---");
        motorcycle1.displayDetails();
        motorcycle1.StartEngine();
        motorcycle1.Moving();
        motorcycle1.StopEngine();

        System.out.println("\n--- Motorcycle 2 ---");
        motorcycle2.displayDetails();
        motorcycle2.StartEngine();
        motorcycle2.Moving();
        motorcycle2.StopEngine();

        System.out.println("\n--- Truck 1 ---");
        truck1.displayDetails();
        truck1.StartEngine();
        truck1.Moving();
        truck1.StopEngine();

        System.out.println("\n--- Truck 2 ---");
        truck2.displayDetails();
        truck2.StartEngine();
        truck2.Moving();
        truck2.StopEngine();

        input.close();
    }
}
