package com.engdigest.myfirstproj.controller;
import com.engdigest.myfirstproj.model.Asset;
import com.engdigest.myfirstproj.repository.AssetRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private AssetRepository assetRepository;

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        List<Asset> assets = assetRepository.findAll();

        long totalMachine = assets.size();
        long onlineCount = assets.stream().filter(a -> "Online".equalsIgnoreCase(a.getStatus())).count();
        long offlineCount = assets.stream().filter(a -> "Offline".equalsIgnoreCase(a.getStatus())).count();

        model.addAttribute("totalMachine", totalMachine);
        model.addAttribute("onlineCount", onlineCount);
        model.addAttribute("offlineCount", offlineCount);

        return "dashboard";  // dashboard.html template
    }
}


