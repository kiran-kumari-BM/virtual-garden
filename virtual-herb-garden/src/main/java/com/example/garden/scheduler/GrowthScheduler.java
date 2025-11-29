package com.example.garden.scheduler;

import com.example.garden.model.HerbPlant;
import com.example.garden.service.GardenService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class GrowthScheduler {

    private final GardenService gardenService;

    public GrowthScheduler(GardenService gardenService) {
        this.gardenService = gardenService;
    }

    /**
     * Every 60 seconds increase growth by 5%.
     */
    @Scheduled(fixedRate = 600)
    public void simulateGrowth() {
        gardenService.autoGrowPlants(5);
    }
}
