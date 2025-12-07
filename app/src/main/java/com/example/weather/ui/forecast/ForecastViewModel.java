package com.example.weather.ui.forecast;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.weather.data.model.WeatherCast;
import com.example.weather.data.model.WeatherForecast;

import java.util.Collections;
import java.util.List;

public class ForecastViewModel extends ViewModel {

    private final MutableLiveData<String> _cityNameLiveData = new MutableLiveData<>();
    public LiveData<String> getCityNameLiveData() {
        return _cityNameLiveData;
    }
    private final MutableLiveData<List<WeatherCast>> _dailyForecastsLiveData = new MutableLiveData<>();
    public LiveData<List<WeatherCast>> getDailyForecastsLiveData() {
        return _dailyForecastsLiveData;
    }

    public ForecastViewModel() {
        // 默认初始化为空列表
        _dailyForecastsLiveData.setValue(Collections.<WeatherCast>emptyList());
    }

    //接收并设置天气预报数据
    public void setForecastData(WeatherForecast forecast) {
        if (forecast != null) {
            _cityNameLiveData.setValue(forecast.getCity());
            _dailyForecastsLiveData.setValue(forecast.getCasts());
        } else {
            _cityNameLiveData.setValue("未知城市");
            _dailyForecastsLiveData.setValue(Collections.<WeatherCast>emptyList());
        }
    }
}