package com.engdigest.myfirstproj.controller;


import com.engdigest.myfirstproj.model.Alert;
import com.engdigest.myfirstproj.model.Telemetry;
import com.engdigest.myfirstproj.repository.TelemetryRepository;
import com.engdigest.myfirstproj.services.TelemetryService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tele")
@CrossOrigin
public class TelemetryController {
    private TelemetryRepository telemetryRepository;
    private TelemetryService ts;

    public TelemetryController(TelemetryService ts)
    {
        this.ts = ts;
    }

    @GetMapping("/{id}")
    public List<Telemetry> getTelemetryById(@PathVariable String id)
    {
        return ts.getTelemetryByAssetId(id);
    }

    @GetMapping("/tele/{assetId}")
    public String viewTelemetry(@PathVariable String assetId, Model model) {
        List<Telemetry> telemetryList = telemetryRepository.findByAssetId(assetId);
        model.addAttribute("telemetryList", telemetryList);
        return "telemetry";
    }


    @PostMapping
    public Telemetry putTele(@RequestBody Telemetry tt)
    {
        System.out.println("Received: " + tt); // DEBUG LINE
        return ts.saveEntry(tt);

    }

    @GetMapping("/alerts")
    public List<Alert> getAllAlerts() {
        return ts.getAllAlerts();
    }

    @PutMapping("/{id}")

    public Telemetry updateTele(@PathVariable String id,@RequestBody Telemetry tt)
    {
        return ts.updateTelemetry(id,tt).orElse(null);
    }
    @DeleteMapping("{id}")
    public String deleteTelemetryy(@PathVariable String id) {
        ts.deleteTelemetry(id);
        return "Telemetry with ID " + id + " deleted successfully";
    }
    @GetMapping("/{id}/telemetry")
    public String getTelemetry(@PathVariable String id, Model model) {

        List<Telemetry> telemetryList = telemetryRepository.findByAssetId(id);

        System.out.println("Asset ID: " + id);
        System.out.println("Telemetry Size: " + telemetryList.size());

        model.addAttribute("telemetryList", telemetryList);
        model.addAttribute("assetId", id);

        return "telemetry";
    }

}
