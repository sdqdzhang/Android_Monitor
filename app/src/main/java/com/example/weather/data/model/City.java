package com.example.weather.data.model;

public class City {
    private String cityName;
    private String adCode;
    private boolean isSelected;

    public City(String cityName, String adCode) {
        this.cityName = cityName;
        this.adCode = adCode;
        this.isSelected = false;
    }

    // --- Getters ---

    public String getCityName() {
        return cityName;
    }

    public String getAdCode() {
        return adCode;
    }

    public boolean isSelected() {
        return isSelected;
    }

    // --- Setters ---

    public void setSelected(boolean selected) {
        isSelected = selected;
    }

}