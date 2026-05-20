package com.engdigest.myfirstproj.controller;

import com.engdigest.myfirstproj.model.MaintainanceLog;
import com.engdigest.myfirstproj.repository.MaintainanceRepository;
import com.engdigest.myfirstproj.services.MaintainanceServices;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/assets")
@CrossOrigin


public class MaintatinanceController {
    private final MaintainanceServices maintenanceService;
    private  final MaintainanceRepository maintainanceRepository;
    @GetMapping("/maintenance")
    public String getMaintenanceLogs(Model model) {
        List<MaintainanceLog> logs = maintainanceRepository.findAll();
        model.addAttribute("logs", logs);
        return "maintenance";
    }

    public  MaintatinanceController(MaintainanceServices maintenanceService, MaintainanceRepository maintainanceRepository) {
        this.maintenanceService = maintenanceService;
        this.maintainanceRepository = maintainanceRepository;
    }

    @PostMapping
    public MaintainanceLog logMaintenance(@RequestBody MaintainanceLog log) {
        return maintenanceService.logMaintenance(log);
    }

    // Get maintenance logs by asset
    @GetMapping("/{assetId}")
    public List<MaintainanceLog> getMaintenance(@PathVariable String assetId) {
        return maintenanceService.getMaintenanceLogs(assetId);
    }

    @PutMapping("/{id}")

    public MaintainanceLog updateMaintaince(@PathVariable String id,@RequestBody MaintainanceLog ml)
    {
        return maintenanceService.updateMaintenance(id,ml);
    }
    @DeleteMapping("/{id}")
    public String deleteLog(@PathVariable String id) {
        maintenanceService.deleteMaintenance(id);
        return "Maintenance log with ID " + id + " deleted successfully";
    }




}
