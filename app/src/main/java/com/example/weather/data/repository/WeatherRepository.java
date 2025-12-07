package com.example.weather.data.repository;

import com.example.weather.data.model.WeatherResponse;
import com.example.weather.network.AmapWeatherService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class WeatherRepository {

    private final AmapWeatherService weatherService;
    private final ExecutorService executor;

    public WeatherRepository() {
        this.weatherService = new AmapWeatherService();
        this.executor = Executors.newSingleThreadExecutor();
    }

    public void fetchWeatherForecast(final String adCode, final WeatherCallback callback) {

        executor.submit(new Runnable() {
            @Override
            public void run() {
                final WeatherResponse liveResponse = weatherService.getLiveWeather(adCode);

                final WeatherResponse forecastResponse = weatherService.getForecastWeather(adCode);

                if (liveResponse != null && forecastResponse != null) {

                    WeatherResponse finalResponse = new WeatherResponse();

                    finalResponse.setLives(liveResponse.getLives());

                    finalResponse.setForecasts(forecastResponse.getForecasts());

                    callback.onSuccess(finalResponse);
                } else {
                    callback.onError("获取实时或预报天气数据失败，请检查数据解析或网络连接。");
                }
            }
        });
    }

    public void shutdown() {
        executor.shutdown();
    }
}