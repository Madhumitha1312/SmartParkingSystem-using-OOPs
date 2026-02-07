package com.codegnan.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.codegnan.exceptions.SlotNotAvailableException;
import com.codegnan.model.Bike;
import com.codegnan.model.Car;
import com.codegnan.model.ParkingSlot;
import com.codegnan.model.Ticket;
import com.codegnan.model.Truck;
import com.codegnan.model.Vehicle;

public class ParkingService {

    private List<ParkingSlot> slots = new ArrayList<>();
    private Map<String, Ticket> activeTickets = new HashMap<>(); // reg -> ticket
    private Map<Integer, Ticket> ticketHistory = new HashMap<>(); // id -> ticket

    private static final double CAR_RATE   = 20.0;
    private static final double BIKE_RATE  = 10.0;
    private static final double TRUCK_RATE = 30.0;

    private int nextTicketId = 1;

    public ParkingService() {
        setupSlots(10, 10, 10);
    }

    public void setupSlots(int carCount, int bikeCount, int truckCount) {
        slots.clear();
        int id = 1;
        for (int i = 0; i < carCount; i++) slots.add(new ParkingSlot(id++, "CAR"));
        for (int i = 0; i < bikeCount; i++) slots.add(new ParkingSlot(id++, "BIKE"));
        for (int i = 0; i < truckCount; i++) slots.add(new ParkingSlot(id++, "TRUCK"));
    }

    public Vehicle createVehicle(String type, String regNumber, String ownerName) {
        if (type == null) return null;
        type = type.trim().toLowerCase();
        switch (type) {
            case "car": return new Car(regNumber, ownerName);
            case "bike": return new Bike(regNumber, ownerName);
            case "truck": return new Truck(regNumber, ownerName);
            default: return null;
        }
    }

    
    public Ticket parkVehicle(Vehicle vehicle) throws SlotNotAvailableException {
        if (vehicle == null) throw new IllegalArgumentException("Vehicle cannot be null");
        String reg = vehicle.getRegNumber();
        if (activeTickets.containsKey(reg)) {
            System.out.println("Vehicle already parked: " + reg);
            return activeTickets.get(reg);
        }

        String neededType = vehicle.getType();
        for (ParkingSlot slot : slots) {
            if (slot.isAvailable() && slot.getSlotType().equalsIgnoreCase(neededType)) {
                slot.occupy();
                int ticketId = nextTicketId++;
                Ticket ticket = new Ticket(ticketId, vehicle, slot);
                activeTickets.put(reg, ticket);
                ticketHistory.put(ticketId, ticket);
                System.out.println("Parked at slot: " + slot.getSlotId() + ", Ticket Id: " + ticketId);
                return ticket;
            }
        }

        throw new SlotNotAvailableException("No available " + neededType + " slots currently.");
    }

    
    public Ticket exitVehicleAndCloseTicket(String regNumber) {
        Ticket ticket = activeTickets.get(regNumber);
        if (ticket == null) {
            System.out.println("Vehicle not found in parking: " + regNumber);
            return null;
        }
        double rate = rateForType(ticket.getVehicle().getType());
        ticket.closeTicketAndCalculate(rate);

        ticket.getSlot().free();

        return ticket;
    }

    
    public boolean processPayment(String regNumber, double paidAmount) {
        Ticket ticket = activeTickets.get(regNumber);

        if (ticket == null) {
            for (Ticket t : ticketHistory.values()) {
                if (t.getVehicle().getRegNumber().equals(regNumber)) {
                    ticket = t;
                    break;
                }
            }
            if (ticket == null) {
                System.out.println("No ticket found for " + regNumber);
                return false;
            }
        }

        boolean success = ticket.pay(paidAmount);
        if (success) {
            activeTickets.remove(regNumber);
            System.out.println("Payment successful...Thank you for visiting");
            return true;
        } else {
            System.out.println("Payment failed (insufficient amount)");
            return false;
        }
    }

    private double rateForType(String type) {
        if (type == null) return CAR_RATE;
        switch (type.toUpperCase()) {
            case "CAR": return CAR_RATE;
            case "BIKE": return BIKE_RATE;
            case "TRUCK": return TRUCK_RATE;
            default: return CAR_RATE;
        }
    }

    public void viewAvailableSlots() {
        int car = 0, bike = 0, truck = 0;
        for (ParkingSlot s : slots) {
            if (!s.isAvailable()) continue;
            switch (s.getSlotType().toUpperCase()) {
                case "CAR": car++; break;
                case "BIKE": bike++; break;
                case "TRUCK": truck++; break;
            }
        }
        System.out.println("Available Slots -> Cars: " + car + ", Bikes: " + bike + ", Trucks: " + truck);
    }

    public void viewParkedVehicles() {
        if (activeTickets.isEmpty()) {
            System.out.println("No vehicles parked currently.");
            return;
        }
        for (Ticket t : activeTickets.values()) {
            System.out.println(t);
        }
    }

    public void searchVehicle(String regNumber) {
        Ticket t = activeTickets.get(regNumber);
        if (t != null) System.out.println("Found (active): " + t);
        else System.out.println("Vehicle not parked: " + regNumber);
    }

    public void viewAllSlots() {
        for (ParkingSlot s : slots) System.out.println(s);
    }

    public Map<String, Ticket> getActiveTickets() { return activeTickets; }
    public Map<Integer, Ticket> getTicketHistory() { return ticketHistory; }
}
