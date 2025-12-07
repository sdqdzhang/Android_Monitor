package com.example.weather.data.model;

import java.util.List;

/**
 * 对应高德地图API返回的'forecasts'数组中的单个预报对象。
 * 包含城市信息和每日预报列表 (casts)。
 * 示例返回值: 
 * "forecasts":[{"city":"深圳市","adcode":"440300", ... ,"casts": [...]}]
 */
public class WeatherForecast {

    private String city;        // 城市名称
    private String adcode;      // 城市编码
    private String province;    // 省份名称
    private String reporttime;  // 报告时间
    private List<WeatherCast> casts; // 每日天气预报列表

    // --- Getters ---

    public String getCity() {
        return city;
    }

    public String getAdcode() {
        return adcode;
    }

    public String getProvince() {
        return province;
    }

    public String getReporttime() {
        return reporttime;
    }

    public List<WeatherCast> getCasts() {
        return casts;
    }

    // --- Setters ---

    public void setCity(String city) {
        this.city = city;
    }

    public void setAdcode(String adcode) {
        this.adcode = adcode;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public void setReporttime(String reporttime) {
        this.reporttime = reporttime;
    }

    public void setCasts(List<WeatherCast> casts) {
        this.casts = casts;
    }
}