package com.example.nlq515_lab1;

public class AidShip extends Ship implements EmergencySupport {

    private String aidType;
    private int suppliesOnBoard;
    private boolean hasHelipad;

    public AidShip(String name, String registrationNumber, double tonnage, int crewSize,
                   String currentPort, String aidType, int suppliesOnBoard, boolean hasHelipad) {
        super(name, registrationNumber, tonnage, crewSize, currentPort);
        this.aidType = aidType;
        this.suppliesOnBoard = suppliesOnBoard;
        this.hasHelipad = hasHelipad;
    }

    @Override
    public void dock(String port) {
        super.dock(port);
        unloadSupplies();
    }

    private void unloadSupplies() {
        if (suppliesOnBoard > 0) {
            System.out.println("Aid Ship " + getName() + " is unloading " + suppliesOnBoard + " units of " + aidType + ".");
        }
        suppliesOnBoard = 0;
    }

    @Override
    public void deployAid() {
        System.out.println("Aid Ship " + getName() + " is deploying " + suppliesOnBoard + " units of " + aidType + ".");
        suppliesOnBoard = 0;
    }

    @Override
    public String getEmergencyReadinessReport() {
        return "Aid Ship Emergency Report:\n"
             + "Name: " + getName() + "\n"
             + "Aid Type: " + aidType + "\n"
             + "Supplies on Board: " + suppliesOnBoard + "\n"
             + "Helipad: " + (hasHelipad ? "Available" : "Not Available");
    }

    @Override
    public String toString() {
        return "Aid Ship [name=" + getName() + ", registrationNumber=" + getRegistrationNumber()
                + ", tonnage=" + getTonnage() + ", crewSize=" + getCrewSize()
                + ", currentSpeed=" + getCurrentSpeed() + ", currentPort=" + getCurrentPort()
                + ", aidType=" + aidType + ", suppliesOnBoard=" + suppliesOnBoard
                + ", hasHelipad=" + hasHelipad + " ]";
    }

    // Getters/setters
    public String getAidType() { return aidType; }
    public void setAidType(String aidType) { this.aidType = aidType; }
    public int getSuppliesOnBoard() { return suppliesOnBoard; }
    public void setSuppliesOnBoard(int suppliesOnBoard) { this.suppliesOnBoard = suppliesOnBoard; }
    public boolean isHasHelipad() { return hasHelipad; }
    public void setHasHelipad(boolean hasHelipad) { this.hasHelipad = hasHelipad; }
}
