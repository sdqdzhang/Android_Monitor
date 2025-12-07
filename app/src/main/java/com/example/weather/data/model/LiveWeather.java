package com.example.weather.data.model;

/**
 * 对应高德地图实时天气API返回的 'lives' 数组中的单个对象。
 */
public class LiveWeather {

    private String province;
    private String city;
    private String adcode;
    private String weather;         // 实时天气现象 (阴, 晴, 多云等)
    private String temperature;     // 实时温度 (整数)
    private String winddirection;   // 风向
    private String windpower;       // 风力
    private String humidity;
    private String reporttime;      // 报告时间
    private String temperature_float; // 实时温度 (浮点数)
    private String humidity_float;

    // --- Getters ---

    public String getWeather() {
        return weather;
    }

    public String getCity() {
        return city;
    }

    public String getTemperature() {
        return temperature;
    }

    public String getWinddirection() {
        return winddirection;
    }

    public String getWindpower() {
        return windpower;
    }

    // 省略其他字段的 Getter/Setter，这里仅列出核心字段
}