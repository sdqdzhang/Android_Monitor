package com.example.weather.ui.city;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.weather.data.model.City;
import com.example.weather.data.model.WeatherResponse;
import com.example.weather.data.repository.WeatherCallback;
import com.example.weather.data.repository.WeatherRepository;
import com.example.weather.data.source.CityDataSource;

import java.util.List;

public class CityViewModel extends ViewModel {

    private final WeatherRepository weatherRepository;

    private final MutableLiveData<List<City>> _cityListLiveData = new MutableLiveData<>();
    public LiveData<List<City>> getCityListLiveData() {
        return _cityListLiveData;
    }

    private final MutableLiveData<WeatherResponse> _weatherLiveData = new MutableLiveData<>();
    public LiveData<WeatherResponse> getWeatherLiveData() {
        return _weatherLiveData;
    }

    private final MutableLiveData<String> _errorLiveData = new MutableLiveData<>();
    public LiveData<String> getErrorLiveData() {
        return _errorLiveData;
    }

    // 存储当前选中的城市的adCode
    private City currentSelectedCity;

    public CityViewModel(WeatherRepository repository) {
        this.weatherRepository = repository;

        // 1. 初始化城市列表
        List<City> initialCities = CityDataSource.getInitialCityList();
        _cityListLiveData.setValue(initialCities);

        // 2. 默认选中第一个城市并请求天气
        for (City city : initialCities) {
            if (city.isSelected()) {
                currentSelectedCity = city;
                fetchWeather(city.getAdCode());
                break;
            }
        }
    }

    public void selectCity(City selectedCity) {
        if (currentSelectedCity != null && currentSelectedCity.getAdCode().equals(selectedCity.getAdCode())) {
            return;
        }

        // 1. 更新城市列表中的选中状态
        List<City> currentList = _cityListLiveData.getValue();
        if (currentList != null) {
            for (City city : currentList) {
                city.setSelected(false);
            }
            selectedCity.setSelected(true);
            currentSelectedCity = selectedCity;
            _cityListLiveData.setValue(currentList);
        }

        // 2. 发起网络请求获取天气数据
        fetchWeather(selectedCity.getAdCode());
    }

    private void fetchWeather(String adCode) {
        _errorLiveData.setValue("正在加载...");

        weatherRepository.fetchWeatherForecast(adCode, new WeatherCallback() {
            @Override
            public void onSuccess(WeatherResponse response) {
                if (response != null) {
                    _weatherLiveData.postValue(response);
                    _errorLiveData.postValue(null);
                } else {
                    _errorLiveData.postValue("API返回数据为空。");
                }
            }

            @Override
            public void onError(String message) {
                _errorLiveData.postValue(message);
            }
        });
    }

    public City getCurrentSelectedCity() {
        return currentSelectedCity;
    }
}