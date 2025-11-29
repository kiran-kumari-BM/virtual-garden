package com.example.garden.controller;

import com.example.garden.dto.AddPlantRequest;
import com.example.garden.model.HerbPlant;
import com.example.garden.service.GardenService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/garden")
public class GardenController {

    private final GardenService gardenService;

    public GardenController(GardenService gardenService) {
        this.gardenService = gardenService;
    }

    @GetMapping
    public List<HerbPlant> getAllPlants() {
        return gardenService.getAllPlants();
    }

    @PostMapping
    public HerbPlant addPlant(@RequestBody AddPlantRequest request) {
        return gardenService.addPlant(request);
    }

    @DeleteMapping("/{id}")
    public void deletePlant(@PathVariable Long id) {
        gardenService.removePlant(id);
    }

    @PostMapping("/{id}/water")
    public HerbPlant waterPlant(@PathVariable Long id) {
        return gardenService.waterPlant(id);
    }

    @PostMapping("/{id}/harvest")
    public HerbPlant harvestPlant(@PathVariable Long id) {
        return gardenService.harvestPlant(id);
    }
}
