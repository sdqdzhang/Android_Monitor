package com.example.weather.ui.city;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weather.R;
import com.example.weather.data.model.City;
import com.example.weather.data.model.WeatherCast;
import com.example.weather.data.model.WeatherForecast;
import com.example.weather.data.model.WeatherResponse;
import com.example.weather.ui.city.adapter.CityButtonAdapter;
import com.example.weather.data.model.LiveWeather;

import java.util.Collections;
import java.util.Locale;


public class CityFragment extends Fragment implements CityButtonAdapter.OnCityClickListener {

    private CityViewModel viewModel;
    private CityButtonAdapter cityAdapter;

    private TextView tvCityName;
    private TextView tvCurrentTemp;

    private TextView tvMaxminTemp;

    private TextView tvWeatherCondition;

    private TextView tvCurrentWind;

    // Day Card Views
    private TextView tvDayWeather;
    private TextView tvDayTemp;
    private TextView tvDayWind;

    private TextView tvNightWeather;
    private TextView tvNightTemp;
    private TextView tvNightWind;

    private View loadingOverlay; //用于覆盖内容显示加载中，这里用 tvCurrentTemp

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_city, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(CityViewModel.class);

        initViews(view);
        initCitySelectionRecyclerView(view);
        observeViewModel();
    }

    private void initViews(View view) {
        tvCityName = view.findViewById(R.id.tv_city_name);
        tvCurrentTemp = view.findViewById(R.id.tv_current_temp);
        tvMaxminTemp= view.findViewById(R.id.tv_max_min_temp);
        tvWeatherCondition=view.findViewById(R.id.tv_weather_condition);

        tvCurrentWind = view.findViewById(R.id.tv_current_wind);

        View dayCardRoot = view.findViewById(R.id.card_day).getRootView();
        tvDayWeather = dayCardRoot.findViewById(R.id.tv_day_weather);
        tvDayTemp = dayCardRoot.findViewById(R.id.tv_day_temp);
        tvDayWind = dayCardRoot.findViewById(R.id.tv_day_wind);

        View nightCardRoot = view.findViewById(R.id.card_night).getRootView();
        tvNightWeather = nightCardRoot.findViewById(R.id.tv_night_weather);
        tvNightTemp = nightCardRoot.findViewById(R.id.tv_night_temp);
        tvNightWind = nightCardRoot.findViewById(R.id.tv_night_wind);
    }


    private void initCitySelectionRecyclerView(View view) {
        RecyclerView rvCitySelection = view.findViewById(R.id.rv_city_selection);

        cityAdapter = new CityButtonAdapter(Collections.<City>emptyList(), this);
        // 使用 GridLayoutManager 实现城市按钮的网格布局
        rvCitySelection.setLayoutManager(new GridLayoutManager(getContext(), 4));
        rvCitySelection.setAdapter(cityAdapter);
    }

    private void observeViewModel() {
        // 1. 观察城市列表 LiveData
        viewModel.getCityListLiveData().observe(getViewLifecycleOwner(), cityList -> {
            if (cityList != null) {
                cityAdapter.updateCityList(cityList);
            }
        });

        // 2. 观察天气数据 LiveData
        // 【修正点 1】：由于 ViewModel 现在返回 LiveData<WeatherResponse>，这里的类型匹配了
        viewModel.getWeatherLiveData().observe(getViewLifecycleOwner(), this::updateWeatherUI);

        // 3. 观察错误/加载状态 (使用 tvCurrentTemp 暂时显示状态)
        viewModel.getErrorLiveData().observe(getViewLifecycleOwner(), statusMessage -> {
            if (statusMessage != null) {
                // 如果是加载或错误信息，在主温度位置提示
                tvCurrentTemp.setText(statusMessage);
            }
            // 当 getWeatherLiveData 成功更新时，会覆盖掉这里的加载/错误信息
        });
    }

    /**
     * 根据获取到的 WeatherResponse (包含实时和预报数据) 更新 UI 上的所有天气信息
     */
    private void updateWeatherUI(WeatherResponse response) { // 【修正点 1】：参数类型改为 WeatherResponse
        // 检查数据完整性
        if (response == null || response.getLives() == null || response.getLives().isEmpty() ||
                response.getForecasts() == null || response.getForecasts().isEmpty()) {

            // 确保显示当前选择的城市名称
            tvCityName.setText(viewModel.getCurrentSelectedCity().getCityName());
            tvCurrentTemp.setText("--°C");
            tvWeatherCondition.setText("数据加载失败");
            tvCurrentWind.setText("风力信息缺失");
            tvMaxminTemp.setText("--");
            clearWeatherDetails();
            return;
        }

        // --- 提取数据 ---
        LiveWeather liveWeather = response.getLives().get(0);

        // Note: forecasts 字段是一个 List<WeatherForecast>，我们取第一个元素
        WeatherForecast forecastData = response.getForecasts().get(0);
        WeatherCast todayCast = forecastData.getCasts().get(0); // 获取当天的预报数据

        // --- 更新主界面 (使用实时数据) ---

        // 1. 城市名称：使用实时数据中的城市名
        tvCityName.setText(liveWeather.getCity());

        // 2. 实时温度
        tvCurrentTemp.setText(String.format(Locale.getDefault(), "%s°C", liveWeather.getTemperature()));

        // 3. 实时天气状况
        tvWeatherCondition.setText(liveWeather.getWeather());

        // 4. 实时风力风向
        tvCurrentWind.setText(String.format(Locale.getDefault(), "%s风%s级",
                liveWeather.getWinddirection(), liveWeather.getWindpower()));

        // 5. 总最高最低温度 (使用预报数据)
        tvMaxminTemp.setText(String.format(Locale.getDefault(), "最高 %s° / 最低 %s°",
                todayCast.getDaytemp(), todayCast.getNighttemp()));


        // --- 更新白天卡片 (card_day_weather) ---
        tvDayWeather.setText(todayCast.getDayweather());
        tvDayTemp.setText(String.format(Locale.getDefault(), "%s°C", todayCast.getDaytemp()));
        tvDayWind.setText(String.format(Locale.getDefault(), "%s风%s级",
                todayCast.getDaywind(), todayCast.getDaypower()));

        // --- 更新夜间卡片 (card_night_weather) ---
        tvNightWeather.setText(todayCast.getNightweather());
        tvNightTemp.setText(String.format(Locale.getDefault(), "%s°C", todayCast.getNighttemp()));
        tvNightWind.setText(String.format(Locale.getDefault(), "%s风%s级",
                todayCast.getNightwind(), todayCast.getNightpower()));
    }

    private void clearWeatherDetails() {
        tvDayWeather.setText("--");
        tvDayTemp.setText("--");
        tvDayWind.setText("--");
        tvNightWeather.setText("--");
        tvNightTemp.setText("--");
        tvNightWind.setText("--");
    }

    /**
     * CityButtonAdapter.OnCityClickListener 接口实现
     */
    @Override
    public void onCityClick(City city) {
        // ==========================================================
        //ANR 演示点植入
        // 阻塞主线程超过 5 秒的 ANR 阈值，以触发 AnrMonitor 的报警
        try {
            System.err.println("[SDK-ANR Test]: 主线程开始阻塞 8000ms，等待 SDK 报警...");
            // 插入阻塞代码，确保阻塞时间长于你的 AnrMonitor.ANR_THRESHOLD_MS (5000ms)
            Thread.sleep(8000);
            System.err.println("[SDK-ANR Test]: 主线程阻塞结束。");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // ==========================================================
        viewModel.selectCity(city);
    }
}