package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

public class AirQuality {

    @Json(name = "aqi")
    private int aqi;

    public int getAqi() {
        return aqi;
    }

    /**
     * Retourne le libellé en français selon la documentation OpenWeather :
     * 1 = Bon, 2 = Correct, 3 = Modéré, 4 = Médiocre, 5 = Très mauvais
     */
    public String getAqiLabel() {
        switch (aqi) {
            case 1: return "Bon";
            case 2: return "Correct";
            case 3: return "Modéré";
            case 4: return "Médiocre";
            case 5: return "Très mauvais";
            default: return "Inconnu";
        }
    }
}

