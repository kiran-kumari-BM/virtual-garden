package com.example.garden.service;

import com.example.garden.dto.AddPlantRequest;
import com.example.garden.model.HerbPlant;
import com.example.garden.model.PlantStage;
import com.example.garden.repository.HerbPlantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class GardenService {

    private final HerbPlantRepository herbPlantRepository;

    public GardenService(HerbPlantRepository herbPlantRepository) {
        this.herbPlantRepository = herbPlantRepository;
    }

    public List<HerbPlant> getAllPlants() {
        return herbPlantRepository.findAll();
    }

    public HerbPlant addPlant(AddPlantRequest request) {
        HerbPlant plant = new HerbPlant(
                request.getHerbName(),
                request.getRowIndex(),
                request.getColIndex()
        );
        return herbPlantRepository.save(plant);
    }

    public void removePlant(Long id) {
        herbPlantRepository.deleteById(id);
    }

    @Transactional
    public HerbPlant waterPlant(Long id) {
        HerbPlant plant = herbPlantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Plant not found"));

        if (!plant.isHarvested()) {
            int newProgress = Math.min(100, plant.getProgress() + 20);
            plant.setProgress(newProgress);
            plant.setLastUpdatedAt(LocalDateTime.now());
            updateStageFromProgress(plant);
        }

        return plant;
    }

    @Transactional
    public HerbPlant harvestPlant(Long id) {
        HerbPlant plant = herbPlantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Plant not found"));

        if (plant.getStage() == PlantStage.MATURE && !plant.isHarvested()) {
            plant.setHarvested(true);
            plant.setStage(PlantStage.HARVESTED);
            plant.setLastUpdatedAt(LocalDateTime.now());
        }

        return plant;
    }

    @Transactional
    public void autoGrowPlants(int increment) {
        List<HerbPlant> plants = herbPlantRepository.findAll();
        for (HerbPlant plant : plants) {
            if (plant.isHarvested()) {
                continue;
            }
            int newProgress = Math.min(100, plant.getProgress() + increment);
            plant.setProgress(newProgress);
            plant.setLastUpdatedAt(LocalDateTime.now());
            updateStageFromProgress(plant);
        }
    }

    private void updateStageFromProgress(HerbPlant plant) {
        int p = plant.getProgress();
        if (plant.isHarvested()) {
            plant.setStage(PlantStage.HARVESTED);
        } else if (p < 33) {
            plant.setStage(PlantStage.SEED);
        } else if (p < 66) {
            plant.setStage(PlantStage.SPROUT);
        } else {
            plant.setStage(PlantStage.MATURE);
        }
    }

    private int getGrowthRateForHerb(String herbName) {
        switch (herbName.toLowerCase()) {
            case "basil":
            case "mint":
                return 8;   // fast growers
    
            case "rosemary":
            case "lavender":
                return 3;   // slow growers
    
            case "tomato":
            case "chili pepper":
                return 5;   // medium growers
    
            default:
                return 6;   // default
        }
    }
    
}
