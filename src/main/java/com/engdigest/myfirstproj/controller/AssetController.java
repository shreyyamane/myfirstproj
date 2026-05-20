package com.engdigest.myfirstproj.controller;
import com.engdigest.myfirstproj.model.Asset;
import com.engdigest.myfirstproj.model.Telemetry;
import com.engdigest.myfirstproj.repository.AssetRepository;
import com.engdigest.myfirstproj.repository.TelemetryRepository;
import com.engdigest.myfirstproj.services.AssetServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/assets")
@CrossOrigin
public class AssetController {

    private final AssetServices assetService;
    private final AssetRepository assetRepository;
    private final TelemetryRepository telemetryRepository;

    public AssetController(AssetServices assetService, AssetRepository assetRepository,
                           TelemetryRepository telemetryRepository) {
        this.assetService = assetService;
        this.assetRepository = assetRepository;
        this.telemetryRepository = telemetryRepository;
    }

    // --- Thymeleaf page to show all assets ---
    @GetMapping("/list")
    public String getAssetsPage(Model model) {
        List<Asset> assets = assetRepository.findAll();
        model.addAttribute("assets", assets);

        long total = assetRepository.count();
        long online = assetRepository.countByStatus("Online");
        long offline = assetRepository.countByStatus("Offline");

        model.addAttribute("total", total);
        model.addAttribute("online", online);
        model.addAttribute("offline", offline);

        return "assets"; // Thymeleaf template
    }

    // --- Telemetry page ---
    @GetMapping("/{id}/telemetry")
    public String getTelemetry(@PathVariable String id, Model model) {
        List<Telemetry> telemetryList = telemetryRepository.findByAssetId(id);
        model.addAttribute("telemetryList", telemetryList);
        model.addAttribute("assetId", id);
        return "telemetry"; // Thymeleaf template
    }

    // --- JSON APIs ---
    @GetMapping("/api")
    @ResponseBody
    public List<Asset> getAllAssetsJson() {
        return assetService.getAllAssests();
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public Asset getAssetByIdJson(@PathVariable String id) {
        return assetService.getAssetById(id).orElse(null);
    }

    @GetMapping("/count")
    @ResponseBody
    public Map<String, Long> totalMachines() {
        Map<String, Long> map = new HashMap<>();
        map.put("count", assetRepository.count());
        return map;
    }

    @GetMapping("/status")
    @ResponseBody
    public Map<String, Long> machineStatus() {
        long online = assetRepository.countByStatus("Online");
        long offline = assetRepository.countByStatus("Offline");
        Map<String, Long> map = new HashMap<>();
        map.put("online", online);
        map.put("offline", offline);
        return map;
    }
}
/*@Controller
@RequestMapping("/assets")
@CrossOrigin
public class AssetController {

    private AssetServices assetService;
    public AssetController(AssetServices assetService) {
        this.assetService = assetService;
    }

    @PostMapping
    public Asset createAsset(@RequestBody Asset as)
    {
        return assetService.createAsset(as);
    }

    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private TelemetryRepository telemetryRepository;
    @GetMapping("/assets")

    public String getAssets(Model model) {
        List<Asset> assets = assetRepository.findAll();
        model.addAttribute("assets", assets);
        return "assets"; // maps to assets.html
    }


    @GetMapping("/assets/{id}/telemetry")
    public String getTelemetry(@PathVariable String id, Model model) {
        List<Telemetry> telemetryList = telemetryRepository.findByAssetId(id);
        model.addAttribute("telemetryList", telemetryList);
        model.addAttribute("assetId", id);
        return "telemetry"; // maps to telemetry.html
    }

    // Total machines
    @GetMapping("/count")
    public Map<String, Long> totalMachines() {
        //long count = assetRepository.count();
        Long count = assetRepository != null ? assetRepository.count() : 0L;
        Map<String, Long> map = new HashMap<>();
        map.put("count", count);
        return map;
    }

    // Online/Offline machines
    @GetMapping("/status")
    public Map<String, Long> machineStatus() {
        long online = assetRepository.countByStatus("Online");
        long offline = assetRepository.countByStatus("Offline");
        Map<String, Long> map = new HashMap<>();
        map.put("online", online);
        map.put("offline", offline);
        return map;
    }


    @GetMapping
    public List<Asset> getAllAssets()
    {
        return assetService.getAllAssests();
    }

    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable String id)
    {
        return assetService.getAssetById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Asset updateAsset(@PathVariable String id,@RequestBody Asset updatedasset)
    {
        return assetService.getAssetById(id).map(exis->{exis.setName(updatedasset.getName());
        exis.setType(updatedasset.getType());
        exis.setStatus(updatedasset.getStatus());
        return assetService.createAsset(exis);}).orElse(null);
    }
    @DeleteMapping("/{id}")
    public String deleteAsset(@PathVariable String id)
    {
        return assetService.getAssetById(id).map(at->{assetService.deleteAsset(id);
        return "Asset deleted:"+ id+" successfully";
        }).orElse("Asset not deleted:"+ id+" not successfully");
    }



}*/
