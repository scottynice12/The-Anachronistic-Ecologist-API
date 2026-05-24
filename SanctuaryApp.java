package com.eco.sanctuary;

import com.eco.sanctuary.domain.ApexPredator;
import com.eco.sanctuary.domain.PrehistoricEnclosure;
import com.eco.sanctuary.service.TelemetryService;
import java.util.Scanner;

public class SanctuaryApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TelemetryService service = new TelemetryService();

        System.out.println("==========================================");
        System.out.println("  ANACHRONISTIC PADDOCK TELEMETRY SYSTEM  ");
        System.out.println("==========================================\n");

        while (true) {
            System.out.println("Select Predator Type to Deploy:");
            System.out.println("1) Theropod (e.g., T-Rex, Raptor)");
            System.out.println("2) Pterosaur (e.g., Pterodactyl)");
            System.out.println("3) Exit System");
            System.out.print("Enter choice (1-3): ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice == 3) {
                System.out.println("\nShutting down security matrix. Goodbye.");
                break;
            }

            System.out.print("Enter Asset Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Risk Factor (1-10): ");
            int risk = Integer.parseInt(scanner.nextLine());

            // Build the specific predator record based on user selection
            ApexPredator predator = switch (choice) {
                case 1 -> {
                    System.out.print("Enter Estimated Bite Force (Newtons): ");
                    double bite = Double.parseDouble(scanner.nextLine());
                    yield new ApexPredator.Theropod(name, risk, bite, false);
                }
                case 2 -> {
                    System.out.print("Enter Wingspan (Meters): ");
                    double wingspan = Double.parseDouble(scanner.nextLine());
                    yield new ApexPredator.Pterosaur(name, risk, wingspan, 500.0);
                }
                default -> null;
            };

            if (predator == null) {
                System.out.println("Invalid selection. Aborting deployment loop.\n");
                continue;
            }

            // Simulate the destination enclosure
            System.out.println("\n--- Configure Target Enclosure Environment ---");
            System.out.print("Enter Biome Name (e.g., Jungle, Alpine, Desert): ");
            String biome = scanner.nextLine();

            System.out.print("Enter Current Paddock Temperature (Celsius): ");
            double temp = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter Structural Safety Rating (0.0 to 1.0): ");
            double safety = Double.parseDouble(scanner.nextLine());

            PrehistoricEnclosure enclosure = new PrehistoricEnclosure(999, biome, temp, safety);

            // Execute JDK 26 Evaluation Match Engine
            System.out.println("\n================ REPORT ================");
            System.out.println(service.evaluateEnclosureSafety(predator, enclosure));
            System.out.println("STATUS: " + service.determineAlertSeverity(predator.riskFactor()));
            System.out.println("========================================\n");
        }
        scanner.close();
    }
}
