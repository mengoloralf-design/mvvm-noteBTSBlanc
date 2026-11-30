package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;
import java.util.List;

public class AirQualityResponse {

    @Json(name = "list")
    private List<AirQualityItem> list;

    public AirQualityItem getItem() {
        return (list != null && !list.isEmpty()) ? list.get(0) : null;
    }

    public String getAqiLabel() {
        AirQualityItem item = getItem();
        return (item != null && item.getMain() != null) ? item.getMain().getAqiLabel() : "Inconnu";
    }

    public double getPm25() {
        AirQualityItem item = getItem();
        return (item != null && item.getComponents() != null) ? item.getComponents().getPm25() : 0.0;
    }
}