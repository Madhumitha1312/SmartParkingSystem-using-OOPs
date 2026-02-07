package com.codegnan.model;

public abstract class Vehicle {
	
    private String regNumber;
    private String ownerName;
    private String type;

    public Vehicle(String regNumber, String ownerName, String type) {
        super();
        this.regNumber = regNumber;
        this.ownerName = ownerName;
        this.type = type;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public void setRegNumber(String regNumber) {
        this.regNumber = regNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Vehicle [regNumber=" + regNumber + ", ownerName=" + ownerName + ", type=" + type + "]";
    }
}
