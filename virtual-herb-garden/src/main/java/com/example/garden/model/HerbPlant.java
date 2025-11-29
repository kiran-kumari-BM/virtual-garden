package com.example.garden.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class HerbPlant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String herbName;
    private int rowIndex;
    private int colIndex;

    @Enumerated(EnumType.STRING)
    private PlantStage stage;

    // 0–100 growth percentage
    private int progress;

    private boolean harvested;

    private LocalDateTime plantedAt;
    private LocalDateTime lastUpdatedAt;

    public HerbPlant() {
    }

    public HerbPlant(String herbName, int rowIndex, int colIndex) {
        this.herbName = herbName;
        this.rowIndex = rowIndex;
        this.colIndex = colIndex;
        this.stage = PlantStage.SEED;
        this.progress = 0;
        this.harvested = false;
        this.plantedAt = LocalDateTime.now();
        this.lastUpdatedAt = LocalDateTime.now();
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public String getHerbName() {
        return herbName;
    }

    public void setHerbName(String herbName) {
        this.herbName = herbName;
    }

    public int getRowIndex() {
        return rowIndex;
    }

    public void setRowIndex(int rowIndex) {
        this.rowIndex = rowIndex;
    }

    public int getColIndex() {
        return colIndex;
    }

    public void setColIndex(int colIndex) {
        this.colIndex = colIndex;
    }

    public PlantStage getStage() {
        return stage;
    }

    public void setStage(PlantStage stage) {
        this.stage = stage;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public boolean isHarvested() {
        return harvested;
    }

    public void setHarvested(boolean harvested) {
        this.harvested = harvested;
    }

    public LocalDateTime getPlantedAt() {
        return plantedAt;
    }

    public void setPlantedAt(LocalDateTime plantedAt) {
        this.plantedAt = plantedAt;
    }

    public LocalDateTime getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    public void setLastUpdatedAt(LocalDateTime lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }
}
