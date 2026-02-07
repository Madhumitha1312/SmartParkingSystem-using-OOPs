package com.codegnan.model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ticket {
    private int ticketId;
    private Vehicle vehicle;
    private ParkingSlot slot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double amount = 0.0;      
    private boolean paid = false;     
    private LocalDateTime paidTime;

    public Ticket(int ticketId, Vehicle vehicle, ParkingSlot slot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.slot = slot;
        this.entryTime = LocalDateTime.now();
    }

    public int getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSlot getSlot() {
        return slot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public LocalDateTime getPaidTime() {
        return paidTime;
    }

    
    public void closeTicketAndCalculate(double ratePerHour) {
        this.exitTime = LocalDateTime.now();
        Duration dur = Duration.between(entryTime, exitTime);
        long minutes = dur.toMinutes();
        long hours = minutes / 60;
        if (minutes % 60 != 0) hours += 1; 
        if (hours == 0) hours = 1; 
        this.amount = hours * ratePerHour;
    }

   
    public boolean pay(double paidAmount) {
        if (paid) return true;
        if (paidAmount >= amount) {
            this.paid = true;
            this.paidTime = LocalDateTime.now();
            return true;
        }
        return false; 
    }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String et = entryTime != null ? entryTime.format(f) : "N/A";
        String xt = exitTime != null ? exitTime.format(f) : "N/A";
        String paidStatus = paid ? "PAID" : "NOT PAID";
        return "Ticket [id=" + ticketId 
                + ", vehicle=" + vehicle.getRegNumber() 
                + ", slot=" + slot.getSlotId() 
                + ", entry=" + et 
                + ", exit=" + xt 
                + ", amount=" + amount 
                + ", status=" + paidStatus + "]";
    }
}
