package com.engdigest.myfirstproj.services;


import com.engdigest.myfirstproj.model.MaintainanceLog;
import com.engdigest.myfirstproj.repository.MaintainanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaintainanceServices {

    private final MaintainanceRepository maintenanceRepository;

    public MaintainanceServices(MaintainanceRepository maintenanceRepository) {
        this.maintenanceRepository = maintenanceRepository;
    }

    public MaintainanceLog logMaintenance(MaintainanceLog log) {

        return maintenanceRepository.save(log);
    }

    public List<MaintainanceLog> getMaintenanceLogs(String assetId) {
        return maintenanceRepository.findByAssetId(assetId);
    }
    public MaintainanceLog updateMaintenance(String id, MaintainanceLog updatedLog) {
        return maintenanceRepository.findById(id)
                .map(existing -> {
                    existing.setAssetId(updatedLog.getAssetId());
                    existing.setIssue(updatedLog.getIssue());
                    existing.setResolution(updatedLog.getResolution());
                    existing.setEngineerName(updatedLog.getEngineerName());
                    return maintenanceRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Maintenance log not found"));
    }


    public void deleteMaintenance(String id) {
        if (!maintenanceRepository.existsById(id)) {
            throw new RuntimeException("Maintenance log not found");
        }
        maintenanceRepository.deleteById(id);
    }


}
