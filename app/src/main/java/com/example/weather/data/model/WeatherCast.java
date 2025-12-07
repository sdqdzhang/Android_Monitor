package com.example.weather.data.model;

/**
 * 对应高德地图API返回的'casts'数组中的单个对象。
 * 包含某一天的详细天气信息。
 * 示例返回值: 
 * {"date":"2025-12-03","week":"3","dayweather":"多云","nighttemp":"17", ...}
 */
public class WeatherCast {

    private String date;            // 日期
    private String week;            // 星期 (1-7)
    private String dayweather;      // 白天天气现象
    private String nightweather;    // 夜间天气现象
    private String daytemp;         // 白天温度
    private String nighttemp;       // 夜间温度
    private String daywind;         // 白天风向
    private String nightwind;       // 夜间风向
    private String daypower;        // 白天风力
    private String nightpower;      // 夜间风力
    private String daytemp_float;   // 白天温度（浮点数）
    private String nighttemp_float; // 夜间温度（浮点数）

    // --- Getters ---

    public String getDate() {
        return date;
    }

    public String getWeek() {
        return week;
    }

    public String getDayweather() {
        return dayweather;
    }

    public String getNightweather() {
        return nightweather;
    }

    public String getDaytemp() {
        return daytemp;
    }

    public String getNighttemp() {
        return nighttemp;
    }

    public String getDaywind() {
        return daywind;
    }

    public String getNightwind() {
        return nightwind;
    }

    public String getDaypower() {
        return daypower;
    }

    public String getNightpower() {
        return nightpower;
    }

}