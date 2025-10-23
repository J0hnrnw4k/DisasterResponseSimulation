package com.example.nlq515_lab1;

/** Ship specialized for passengers. */
public class PassengerShip extends Ship implements PassengerServices {

    private int passengerCapacity;
    private int passengerCount;
    private int numberOfCabins;
    private boolean entertainment;

    public PassengerShip(String name, String registrationNumber, double tonnage, int crewSize,
                         String currentPort, int passengerCapacity, int passengerCount,
                         int numberOfCabins, boolean entertainment) {
        super(name, registrationNumber, tonnage, crewSize, currentPort);
        this.passengerCapacity = passengerCapacity;
        this.passengerCount = passengerCount;
        this.numberOfCabins = numberOfCabins;
        this.entertainment = entertainment;
    }

    @Override
    public void navigateTo(String destination) {
        setCurrentSpeed(Math.max(getCurrentSpeed(), 18.0));
        System.out.println(getName() + " is navigating to " + destination + " with " + passengerCount + " passengers.");
    }

    @Override
    public void dock(String port) {
        super.dock(port);
        disembarkPassengers();
    }

    /** Unloads all passengers on docking. */
    private void disembarkPassengers() {
        System.out.println(passengerCount + " passengers are disembarking.");
        passengerCount = 0;
    }

    @Override
    public void startEntertainment() {
        if (entertainment) {
            System.out.println(getName() + " is starting entertainment services.");
        } else {
            System.out.println(getName() + " has no entertainment facilities.");
        }
    }

    @Override
    public String getPassengerManifest() {
        return "Passenger Ship Manifest: \n"
             + "Name: " + getName() + " \n"
             + "Passenger Capacity: " + passengerCapacity + "\n"
             + "Cabins: " + numberOfCabins;
    }

    @Override
    public String toString() {
        return "Passenger Ship [name=" + getName()
                + ", registrationNumber=" + getRegistrationNumber()
                + ", tonnage=" + getTonnage()
                + ", crewSize=" + getCrewSize()
                + ", currentSpeed=" + getCurrentSpeed()
                + ", currentPort=" + getCurrentPort()
                + ", passengerCapacity: " + passengerCapacity
                + ", passengerCount: " + passengerCount
                + ", numberOfCabins: " + numberOfCabins
                + ", hasEntertainmentFacilities: " + entertainment + "]";
    }

    // Getters / setters
    public int getPassengerCapacity() { return passengerCapacity; }
    public void setPassengerCapacity(int passengerCapacity) { this.passengerCapacity = passengerCapacity; }
    public int getPassengerCount() { return passengerCount; }
    public void setPassengerCount(int passengerCount) { this.passengerCount = passengerCount; }
    public int getNumberOfCabins() { return numberOfCabins; }
    public void setNumberOfCabins(int numberOfCabins) { this.numberOfCabins = numberOfCabins; }
    public boolean hasEntertainment() { return entertainment; }
    public void setEntertainment(boolean entertainment) { this.entertainment = entertainment; }
}
