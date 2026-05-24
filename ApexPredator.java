package com.eco.sanctuary.domain;

public sealed interface ApexPredator permits ApexPredator.Theropod, ApexPredator.Pterosaur, ApexPredator.MarineReptile {
    
    String name();
    int riskFactor();

    record Theropod(String name, int riskFactor, double biteForceNewtons, boolean packHunter) implements ApexPredator {}
    record Pterosaur(String name, int riskFactor, double wingspanMeters, double nestAltitude) implements ApexPredator {}
    record MarineReptile(String name, int riskFactor, double swimSpeedKnots, int depthRequirementMeters) implements ApexPredator {}
}
