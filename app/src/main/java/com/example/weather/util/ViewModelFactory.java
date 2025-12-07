package com.example.weather.util;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.weather.data.repository.WeatherRepository;
import com.example.weather.ui.city.CityViewModel;
import com.example.weather.ui.forecast.ForecastViewModel;
public class ViewModelFactory extends ViewModelProvider.NewInstanceFactory {

    private final WeatherRepository repository;

    public ViewModelFactory(WeatherRepository repository) {
        this.repository = repository;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(CityViewModel.class)) {
            return (T) new CityViewModel(repository);
        } else if (modelClass.isAssignableFrom(ForecastViewModel.class)) {
            return (T) new ForecastViewModel();
        }
        throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
    }
}