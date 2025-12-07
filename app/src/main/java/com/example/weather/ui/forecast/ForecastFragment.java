package com.example.weather.ui.forecast;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weather.R;
import com.example.weather.ui.forecast.adapter.DailyForecastAdapter;

import java.util.Collections;

public class ForecastFragment extends Fragment {

    private ForecastViewModel viewModel;
    private DailyForecastAdapter forecastAdapter;

    private TextView tvCityName;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_forecast, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(ForecastViewModel.class);

        tvCityName = view.findViewById(R.id.tv_city_name);

        initForecastRecyclerView(view);
        observeViewModel();
    }

    private void initForecastRecyclerView(View view) {
        RecyclerView rvForecast = view.findViewById(R.id.forecast_daily_list);

        forecastAdapter = new DailyForecastAdapter(Collections.emptyList());
        rvForecast.setLayoutManager(new LinearLayoutManager(getContext()));
        rvForecast.setAdapter(forecastAdapter);
    }

    private void observeViewModel() {
        viewModel.getCityNameLiveData().observe(getViewLifecycleOwner(), cityName -> {
            tvCityName.setText(cityName);
        });

        viewModel.getDailyForecastsLiveData().observe(getViewLifecycleOwner(), casts -> {
            if (casts != null) {
                forecastAdapter.updateForecastList(casts);
            }
        });
    }
}