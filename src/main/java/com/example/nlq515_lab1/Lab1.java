package com.example.nlq515_lab1;

public class  Lab1 {
    public static void main(String[] args) {

        // Create units
        AidShip ship = new AidShip("Madleen", "AID-001", 8000, 120, "Melona",
                "Medical", 200, true);
        RescueHelicopter helicopter = new RescueHelicopter("ECHO-7", "Melona",
                50, 0.0, 0.0, true);
        MobileClinicTruck truck = new MobileClinicTruck("TRK-12", "Melona",
                5, 0.0, true);

        // Coordinate response
        DisasterResponseCoordinator coordinator = new DisasterResponseCoordinator();
        coordinator.registerResponder(ship);
        coordinator.registerResponder(helicopter);
        coordinator.registerResponder(truck);

        // Readiness reports
        coordinator.printAllReadinessReports();

        // Deploy
        coordinator.deployAll();

        // State of coordinator
        System.out.println(coordinator);

        // Passenger ship demo
        PassengerShip passengerShip = new PassengerShip("PAL-123", "PAL-123",
                10000, 100, "Melona", 100, 70, 10, true);
        System.out.println(passengerShip);
        passengerShip.navigateTo("Leve");
        passengerShip.startEntertainment();
        passengerShip.dock("Leve");
        System.out.println(passengerShip.getPassengerManifest());
        System.out.println(passengerShip);
    }
}
