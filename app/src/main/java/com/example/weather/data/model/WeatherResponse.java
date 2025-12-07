package com.example.weather.data.model;

import java.util.List;

/**
 * 对应高德地图天气API的完整JSON响应结构。
 * 示例返回值: 
 * {"status":"1", "count":"1", "info":"OK", "infocode":"10000", "forecasts": [...]}
 */
public class WeatherResponse {

    private String status; // 1为成功，0为失败
    private String count;
    private String info;
    private String infocode;
    private List<WeatherForecast> forecasts; // 预报列表，extensions=all时包含多日预报

    private List<LiveWeather> lives;

    public List<LiveWeather> getLives() {
        return lives;
    }



    public String getStatus() {
        return status;
    }

    public String getInfo() {
        return info;
    }

    public List<WeatherForecast> getForecasts() {
        return forecasts;
    }


    public void setStatus(String status) {
        this.status = status;
    }
    public void setLives(List<LiveWeather> lives) {
        this.lives = lives;
    }

    public void setCount(String count) {
        this.count = count;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public void setInfocode(String infocode) {
        this.infocode = infocode;
    }

    public void setForecasts(List<WeatherForecast> forecasts) {
        this.forecasts = forecasts;
    }
}