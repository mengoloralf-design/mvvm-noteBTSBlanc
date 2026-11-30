package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

public class AirQualityItem {

    @Json(name = "main")
    private AirQuality main;

    @Json(name = "components")
    private AirQualityComponents components;

    public AirQuality getMain() { return main; }
    public AirQualityComponents getComponents() { return components; }
}