# Anachronistic Paddock Telemetry System 🦖

A high-performance, interactive terminal control room built to simulate real-time containment analytics for a sanctuary reintroducing prehistoric apex predators. 

This project serves as an advanced backend portfolio piece showcasing cutting-edge, type-safe data design and modern Java execution mechanics without relying on bulky external frameworks.

## 🚀 Key Technical Highlights

* **Zero-Dependency Native Execution:** Bypasses heavy frameworks (like Spring Boot) to deliver a lightning-fast command-line solution using pure, core Java standard libraries.
* **JDK 26 Record Deconstruction:** Leverages structural pattern matching within `switch` blocks to extract data fields directly from records at the compiler level.
* **Compile-Time Exhaustiveness Safety:** Utilizes sealed interfaces (`ApexPredator`) to enforce type limitations, ensuring the compiler catches unhandled asset variations before runtime.
* **Pattern Guard Evaluation:** Implements refined conditional logic via `when` guard clauses to evaluate structural enclosure bounds instantly.

---

## 🛠️ Project Structure

The codebase is organized cleanly to separate data modeling, core business logic, and runtime orchestration:

* `ApexPredator.java` – A sealed interface grouping immutable data records (`Theropod`, `Pterosaur`, `MarineReptile`).
* `PrehistoricEnclosure.java` – An immutable data record tracking paddock mechanics (biome type, thermal index, and safety rating).
* `TelemetryService.java` – The primary evaluation engine executing the pattern matching algorithms.
* `SanctuaryApp.java` – The application's entry point handling the persistent user scanner loop.

---

## 💻 Compilation & Execution

Because this project utilizes cutting-edge features in **Java 26**, you must pass the compiler flags explicitly when building and running natively from your terminal.

### 1. Compile Natively
Navigate to the root project directory and execute the compiler with the preview flags active:
```cmd
javac --enable-preview --release 26 -d . ApexPredator.java PrehistoricEnclosure.java TelemetryService.java SanctuaryApp.java
```

### 2. Launch the Control Room
Boot up the interactive terminal control matrix using the classpath launcher:
```cmd
java --enable-preview -cp . com.eco.sanctuary.SanctuaryApp
```

---

## 🔬 Core Testing Scenarios

Once the system is active, verify the pattern engine's precision using these evaluation pathways:

* **Scenario A (Structural Containment Alert):** Select **Theropod**, name your asset `Spinosaurus`, and set the Enclosure's *Structural Safety Rating* to `0.50`. The system will automatically trigger a critical breach warning because the rating drops below the `0.85` threshold.
* **Scenario B (Environmental Failure Alert):** Select **Pterosaur**, name your asset `Pteranodon`, and change the *Paddock Temperature* to `5.0`°C. The system will flag an immediate hypothermia environment warning.

