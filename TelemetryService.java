package com.eco.sanctuary.service;

import com.eco.sanctuary.domain.ApexPredator;
import com.eco.sanctuary.domain.PrehistoricEnclosure;

public class TelemetryService {

    public String evaluateEnclosureSafety(ApexPredator predator, PrehistoricEnclosure enclosure) {
        return switch (predator) {
            case ApexPredator.Theropod(String name, int risk, double bite, boolean isPack) when enclosure.safetyRating() < 0.85 -> 
                "CRITICAL WARNING: Theropod %s requires immediate containment reinforcement! Safety index low.".formatted(name);
                
            case ApexPredator.Theropod(String name, int risk, double bite, boolean isPack) -> 
                "Theropod %s is currently stable in biome %s.".formatted(name, enclosure.biomeName());
                
            case ApexPredator.Pterosaur(String name, int risk, double wingspan, double alt) when enclosure.currentTemperatureCelsius() < 10.0 -> 
                "ENVIRONMENT FAILURE: Pterosaur %s experiencing mild hypothermia. Activate heat grids in biome %s.".formatted(name, enclosure.biomeName());
                
            case ApexPredator.MarineReptile(String name, int risk, double speed, int depth) when enclosure.biomeName().equalsIgnoreCase("Desert") -> 
                "CRITICAL ABERRATION: Marine life assigned to arid layout! Route %s back to ocean bay instantly.".formatted(name);
                
            default -> "Telemetry system indicates baseline nominal operation for target predator.";
        };
    }

    public String determineAlertSeverity(int globalRiskScore) {
        return switch (globalRiskScore) {
            case int score when score >= 9 -> "RED ALERT: Absolute Breach Matrix Active. Automated orbital grid deployed.";
            case int score when score >= 6 -> "ORANGE ALERT: High threat interaction. Call senior field handlers.";
            case int score when score >= 3 -> "YELLOW ALERT: Routine dietary anomalies noticed.";
            case int score -> "INFO: All paddock systems completely tranquil.";
        };
    }
}
