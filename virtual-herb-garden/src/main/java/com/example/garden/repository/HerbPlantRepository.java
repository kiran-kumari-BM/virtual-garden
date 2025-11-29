package com.example.garden.repository;

import com.example.garden.model.HerbPlant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HerbPlantRepository extends JpaRepository<HerbPlant, Long> {

    List<HerbPlant> findByRowIndexAndColIndex(int rowIndex, int colIndex);
}
