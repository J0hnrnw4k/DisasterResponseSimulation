package com.example.nlq515_lab1;

import java.util.ArrayList;
import java.util.List;

public class DisasterResponseCoordinator {

    private List<EmergencySupport> responders = new ArrayList<>();

    public void registerResponder(EmergencySupport responder) {
        responders.add(responder);
    }

    public void deployAll() {
        System.out.println("Deploying all emergency units:");
        for (EmergencySupport e : responders) {
            e.deployAid();
        }
        System.out.println();
    }

    public void printAllReadinessReports() {
        System.out.println("Emergency Readiness Reports:");
        for (EmergencySupport e : responders) {
            System.out.println(e.getEmergencyReadinessReport());
            System.out.println("=======================================");
        }
        System.out.println();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("DisasterResponseCoordinator [responders=\n");
        for (EmergencySupport e : responders) {
            sb.append(e.toString()).append("\n");
        }
        sb.append("]");
        return sb.toString();
    }

    public List<EmergencySupport> getResponders() {
        return responders;
    }
}
