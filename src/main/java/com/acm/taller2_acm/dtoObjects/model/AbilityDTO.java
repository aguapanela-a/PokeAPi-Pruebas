package com.acm.taller2_acm.dtoObjects.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AbilityDTO {
    private boolean is_hidden;
    private int slot;
    private Map<String, String> ability;

    public boolean isIs_hidden() {
        return is_hidden;
    }

    public void setIs_hidden(boolean is_hidden) {
        this.is_hidden = is_hidden;
    }

    public int getSlot() {
        return slot;
    }

    public void setSlot(int slot) {
        this.slot = slot;
    }

    public Map<String, String> getAbility() {
        return ability;
    }

    public void setAbility(Map<String, String> ability) {
        this.ability = ability;
    }
}
