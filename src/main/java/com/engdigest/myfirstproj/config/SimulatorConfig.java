package com.engdigest.myfirstproj.config;

import com.engdigest.myfirstproj.repository.AlertRepository;
import com.engdigest.myfirstproj.repository.TelemetryRepository;
import com.engdigest.myfirstproj.services.TelemetryService;
import com.engdigest.myfirstproj.simulator.MachineSimulator;
import org.springframework.boot.CommandLineRunner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SimulatorConfig {

    @Bean
    public CommandLineRunner runSimulator(TelemetryService ts,TelemetryRepository tr) {
        return args -> {
            // Create the simulator instance
            MachineSimulator simulator = new MachineSimulator("2",ts,tr );

            // Start it in a new background thread
            Thread thread = new Thread(simulator);
            thread.setDaemon(true); // Ensures the thread stops when the app stops
            thread.start();
        };
    }
}
