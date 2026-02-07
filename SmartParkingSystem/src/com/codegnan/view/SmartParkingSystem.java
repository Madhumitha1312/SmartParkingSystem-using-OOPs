package com.codegnan.view;

import java.util.Scanner;

import com.codegnan.model.Ticket;
import com.codegnan.model.Vehicle;
import com.codegnan.service.ParkingService;
import com.codegnan.exceptions.SlotNotAvailableException;

public class SmartParkingSystem {

    public static void main(String[] args) {
        ParkingService service = new ParkingService();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Enter your choice\n"
                    + "1. Park Vehicle\n"
                    + "2. Exit Vehicle (close ticket & pay)\n"
                    + "3. View Available Slots\n"
                    + "4. View Parked Vehicles\n"
                    + "5. Search Vehicle by RegNumber\n"
                    + "6. View All Slots (Admin)\n"
                    + "7. Exit\n");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Vehicle Type (car/bike/truck):");
                    String type = sc.next();
                    System.out.println("Enter Registration Number:");
                    String reg = sc.next();
                    System.out.println("Enter Owner Name:");
                    String owner = sc.next();
                    Vehicle v = service.createVehicle(type, reg, owner);
                    if (v == null) {
                        System.out.println("Invalid vehicle type.");
                    } else {
                        try {
                            service.parkVehicle(v);
                        } catch (SlotNotAvailableException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                }
                case 2 -> {
                    System.out.println("Enter Registration Number to Exit:");
                    String reg = sc.next();
                    Ticket ticket = service.exitVehicleAndCloseTicket(reg);
                    if (ticket != null) {
                        System.out.println("Total amount to be paid: " + ticket.getAmount());
                        System.out.print("Enter amount paid now: ");
                        double paid = sc.nextDouble();
                        service.processPayment(reg, paid);
                    }
                }
                case 3 -> service.viewAvailableSlots();
                case 4 -> service.viewParkedVehicles();
                case 5 -> {
                    System.out.println("Enter Registration Number to Search:");
                    String reg = sc.next();
                    service.searchVehicle(reg);
                }
                case 6 -> service.viewAllSlots();
                case 7 -> System.out.println("Thank you for visiting...");
                default -> System.out.println("Invalid Choice");
            }
        } while (choice != 7);

        sc.close();
    }
}
