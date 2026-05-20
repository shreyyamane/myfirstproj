

package com.engdigest.myfirstproj.simulator;

import com.engdigest.myfirstproj.model.Telemetry;
import com.engdigest.myfirstproj.repository.TelemetryRepository;
import com.engdigest.myfirstproj.services.TelemetryService;

public class MachineSimulator implements Runnable {

    private final TelemetryService ts;
    private final TelemetryRepository tr;
    private final String assetId;

    public MachineSimulator(String assetId, TelemetryService ts, TelemetryRepository tr) {
        this.assetId = assetId;
        this.ts = ts;
        this.tr = tr;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {

                // 🔹 Fetch latest telemetry from DB
                Telemetry dbData = tr.findTopByAssetIdOrderByIdDesc(assetId);

                if (dbData == null) {
                    System.out.println("No telemetry found for: " + assetId);
                    Thread.sleep(2000);
                    continue;
                }

                // 🔹 Use DB values inside formula (instead of Math.random)
                double temp = 50 + (dbData.getTemperature() % 50);     // 50–100°C
                double rpm = 1000 + (dbData.getRpm() % 500);           // 1000–1500
                double velocity = 10 + (dbData.getVelocity() % 20);    // 10–30

                // 🔹 Create new transformed telemetry
                Telemetry t = new Telemetry(null, assetId, temp, rpm, velocity);

                // 🔹 Send to service
                Telemetry response = ts.saveEntry(t);

                if (response == null) {
                    System.out.println("Telemetry skipped for: " + assetId);
                    break;
                } else {
                    System.out.println("Sending telemetry for: " + assetId);
                    System.out.println("Status: " + assetId + " | Temp: " + String.format("%.2f", temp));
                }

                // 🔥 Alert condition
                if (temp > 80) {
                    System.out.println("!!! ALERT GENERATED for " + assetId + ": "
                            + String.format("%.2f", temp) + "°C");
                    break;
                }

                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            System.out.println("Simulation interrupted for: " + assetId);
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

/*package com.engdigest.myfirstproj.simulator;

import com.engdigest.myfirstproj.model.Telemetry;
import com.engdigest.myfirstproj.services.TelemetryService;

public class MachineSimulator implements Runnable {

    private final TelemetryService ts; // Service handles telemetry & alerts
    private final String assetId;

    public MachineSimulator(String assetId, TelemetryService ts)
    {
        this.assetId = assetId;
        this.ts = ts;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {

                // Generate random telemetry
                double temp = 50 + Math.random() * 50; // 50-100°C
                double rpm = 1000 + Math.random() * 500;
                double velocity = 10 + Math.random() * 20;

                // Create telemetry object
                Telemetry t = new Telemetry(null, assetId, temp, rpm, velocity);

                // Send telemetry to service
                Telemetry response = ts.saveEntry(t);

                if (response == null) {
                    // Telemetry skipped because asset already critical
                    System.out.println("Telemetry skipped for: " + assetId);
                    // Stop sending further telemetry for this asset
                    break;
                } else {
                    System.out.println("Sending telemetry for: " + assetId);
                    System.out.println("Status: " + assetId + " | Temp: " + String.format("%.2f", temp));
                }

                // Check if this telemetry just triggered a CRITICAL alert
                if (temp > 80) {
                    // Alert will be generated inside the service
                    // Stop thread immediately after alert
                    System.out.println("!!! ALERT GENERATED for " + assetId + ": " + String.format("%.2f", temp) + "°C");
                    break;
                }

                Thread.sleep(2000); // Wait before next telemetry
            }
        } catch (InterruptedException e) {
            System.out.println("Simulation interrupted for: " + assetId);
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}*/
