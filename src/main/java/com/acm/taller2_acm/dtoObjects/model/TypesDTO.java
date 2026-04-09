package com.acm.taller2_acm.dtoObjects.model;

import java.util.HashMap;

public class TypesDTO {
    int slot;
    HashMap<String, String> type;

    public int getSlot() {
        return slot;
    }

    public void setSlot(int slot) {
        this.slot = slot;
    }

    public HashMap<String, String> getType() {
        return type;
    }

    public void setType(HashMap<String, String> type) {
        this.type = type;
    }
}
