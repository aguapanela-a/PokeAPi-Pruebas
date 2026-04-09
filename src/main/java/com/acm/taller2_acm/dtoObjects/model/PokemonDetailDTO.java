package com.acm.taller2_acm.dtoObjects.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PokemonDetailDTO {
    private String name;
    private int height;
    private int id;
    private List<AbilityDTO> abilities;
    private List<TypesDTO> types;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<AbilityDTO> getAbilities() {
        return abilities;
    }

    public void setAbilities(List<AbilityDTO> abilities) {
        this.abilities = abilities;
    }

    public List<TypesDTO> getTypes() {
        return types;
    }

    public void setTypes(List<TypesDTO> types) {
        this.types = types;
    }
}
