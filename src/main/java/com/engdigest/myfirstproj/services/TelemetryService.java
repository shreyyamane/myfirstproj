package com.engdigest.myfirstproj.services;


import com.engdigest.myfirstproj.model.Alert;
import com.engdigest.myfirstproj.model.Telemetry;
import com.engdigest.myfirstproj.repository.AlertRepository;
import com.engdigest.myfirstproj.repository.TelemetryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TelemetryService {

    private TelemetryRepository tr;
    private AlertRepository ar;


    public TelemetryService(TelemetryRepository tr,AlertRepository ar)
    {
        this.tr = tr;
        this.ar = ar;
    }

    public Telemetry saveEntry(Telemetry t)
    {
        boolean alertExists = ar.findByAssetId(t.getAssetId()).stream()
                .anyMatch(a -> a.getSeverity().equals("CRITICAL"));

        if (alertExists) {
            System.out.println("Telemetry for " + t.getAssetId() + " skipped: already critical!");
            return null;
        }

        // Save telemetry
        Telemetry saved = tr.save(t);

        // If temperature > 80, create alert if not already exists
        if (t.getTemperature() > 80 && !alertExists) {
            Alert alert = new Alert();
            alert.setAssetId(t.getAssetId());
            alert.setMessage("Temperature exceeded 80°C!");
            alert.setSeverity("CRITICAL");
            ar.save(alert);
            System.out.println("!!! ALERT GENERATED for " + t.getAssetId() + ": " + t.getTemperature() + "°C");
        }

        return saved;
       /* Telemetry s  = tr.save(t);
        if (t.getTemperature() > 80) {
            Alert alert = new Alert();
            alert.setAssetId(t.getAssetId());
            alert.setMessage("Temperature exceeded 80°C!");
            alert.setSeverity("CRITICAL");
            ar.save(alert);
            System.out.println("Saving to DB: " + t);
        }

        return s;*/
    }
    public List<Telemetry> getTelemetryByAssetId(String id)
    {
        return tr.findByAssetId(id);
    }
    public List<Alert> getAllAlerts()
    {
        return  ar.findAll();
    }
    public Optional<Telemetry> updateTelemetry(String id, Telemetry updatedTelemetry)
    {
        return tr.findById(id)
                .map(existing -> {
                    existing.setAssetId(updatedTelemetry.getAssetId());
                    existing.setTemperature(updatedTelemetry.getTemperature());
                    existing.setRpm(updatedTelemetry.getRpm());
                    existing.setVelocity(updatedTelemetry.getVelocity());
                    return tr.save(existing);
                }) //map should return something
               ;
    }

    public void deleteTelemetry(String id) {

        tr.deleteById(id);
    }


}
