package com.example.garden.model;

import javax.persistence.*;

@Entity
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Main herb used, e.g., "Basil", "Mint"
    private String herbName;

    @Column(length = 2000)
    private String description;

    @Column(length = 4000)
    private String instructions;

    public Recipe() {
    }

    public Recipe(String name, String herbName, String description, String instructions) {
        this.name = name;
        this.herbName = herbName;
        this.description = description;
        this.instructions = instructions;
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getHerbName() {
        return herbName;
    }

    public void setHerbName(String herbName) {
        this.herbName = herbName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }
}
