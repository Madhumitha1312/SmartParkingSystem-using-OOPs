package com.codegnan.model;

public class ParkingSlot {
    private int slotId;
    private String slotType; //car, bike, truck
    private boolean available = true;

    public ParkingSlot(int slotId, String slotType) {
        super();
        this.slotId = slotId;
        this.slotType = slotType;
    }

    public int getSlotId() {
        return slotId;
    }

    public String getSlotType() {
        return slotType;
    }

    public boolean isAvailable() {
        return available;
    }

    public void occupy() {
        this.available = false;
    }

    public void free() {
        this.available = true;
    }

    @Override
    public String toString() {
        return "ParkingSlot [slotId=" + slotId + ", slotType=" + slotType + ", available=" + available + "]";
    }
}
