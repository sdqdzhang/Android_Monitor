package com.example.weather;

import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;

import com.example.weather.data.model.WeatherForecast;
import com.example.weather.data.model.WeatherResponse;
import com.example.weather.data.repository.WeatherRepository;
import com.example.weather.ui.city.CityFragment;
import com.example.weather.ui.city.CityViewModel;
import com.example.weather.ui.forecast.ForecastFragment;
import com.example.weather.ui.forecast.ForecastViewModel;
import com.example.weather.util.ViewModelFactory;
import com.example.monitor_sdk.PerformanceConfig;
import com.example.monitor_sdk.PerformanceListener;
import com.example.monitor_sdk.PerformanceManager;
import android.util.Log;

public class MainActivity extends AppCompatActivity implements PerformanceListener {

    private CityViewModel cityViewModel;
    private ForecastViewModel forecastViewModel;

    private final String TAG_CITY = "city_fragment";
    private final String TAG_FORECAST = "forecast_fragment";
    private String currentTag = TAG_CITY; // 默认显示城市界面

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ==========================================================
        //植入点：SDK 初始化
        PerformanceConfig config = PerformanceConfig.builder()
                .setEnableFps(true) // 开启流畅度监控
                .setEnableAnr(true) // 开启 ANR 监控
                .setListener(this)  // 将 MainActivity 自身作为监听器传入
                .build();

        PerformanceManager.getInstance().init(config);
        Log.d("SDK_MONITOR", "Performance SDK initialized.");
        // ==========================================================

        // 初始化 Repository 和 ViewModel
        WeatherRepository repository = new WeatherRepository();
        ViewModelFactory factory = new ViewModelFactory(repository);

        // 使用 ViewModelProvider 获取两个共享的 ViewModel 实例 (Activity Scope)
        cityViewModel = new ViewModelProvider(this, factory).get(CityViewModel.class);
        forecastViewModel = new ViewModelProvider(this, factory).get(ForecastViewModel.class);

        // 观察 CityViewModel 的天气数据变化，并将预报部分传递给 ForecastViewModel
        cityViewModel.getWeatherLiveData().observe(this, response -> {
            if (response != null && response.getForecasts() != null && !response.getForecasts().isEmpty()) {

                // 从 WeatherResponse 中提取 WeatherForecast
                WeatherForecast forecast = response.getForecasts().get(0);

                // 确保传递给 ForecastViewModel 的类型是正确的 WeatherForecast
                forecastViewModel.setForecastData(forecast);
            }
        });

        // 初始化底部导航栏
        LinearLayout tabCity = findViewById(R.id.tab_city);
        LinearLayout tabForecast = findViewById(R.id.tab_forecast);

        tabCity.setOnClickListener(v -> switchFragment(TAG_CITY));
        tabForecast.setOnClickListener(v -> switchFragment(TAG_FORECAST));

        //首次加载 CityFragment
        if (savedInstanceState == null) {

            FragmentManager manager = getSupportFragmentManager();
            manager.beginTransaction()
                    .add(R.id.fragment_container, new CityFragment(), TAG_CITY)
                    .commitNow();

            currentTag = TAG_CITY;
        } else {
            // 如果 Activity 是从后台恢复，确保 currentTag 被正确设置
            // 但在这里，我们简化处理，依赖于 switchFragment 逻辑
            // 并且依赖于 FragmentManager 自动恢复状态。
            // 理论上不需要额外操作，但我们确保 currentTag 状态是正确的。
            // 可以通过 findFragmentByTag 来获取当前显示的 Fragment，这里简化为 TAG_CITY。
            Fragment fragment = getSupportFragmentManager().findFragmentByTag(TAG_CITY);
            if (fragment != null && fragment.isVisible()) {
                currentTag = TAG_CITY;
            } else {
                currentTag = TAG_FORECAST;
            }
        }

        updateTabSelection(currentTag);
    }

    //Fragment 切换逻辑

    private void switchFragment(String tag) {
        if (currentTag.equals(tag)) return;

        FragmentManager manager = getSupportFragmentManager();
        Fragment newFragment = manager.findFragmentByTag(tag);

        if (newFragment == null) {
            if (tag.equals(TAG_CITY)) {
                newFragment = new CityFragment();
            } else {
                newFragment = new ForecastFragment();
            }
        }

        if (newFragment != null) {
            manager.beginTransaction()
                    //替换 Fragment
                    .replace(R.id.fragment_container, newFragment, tag)
                    .commit();
            currentTag = tag;
            updateTabSelection(tag);
        }
    }

    private void updateTabSelection(String selectedTag) {
        findViewById(R.id.tab_city).setSelected(selectedTag.equals(TAG_CITY));
        findViewById(R.id.tab_forecast).setSelected(selectedTag.equals(TAG_FORECAST));
    }

    // ==========================================================
// 🚀 实现 PerformanceListener 接口
    @Override
    public void onFpsDrop(int droppedFrames) {
        String msg = String.format("卡顿发生！丢帧数: %d 帧", droppedFrames);
        Log.w("SDK_FPS", msg);
    }

    @Override
    public void onAnrDetected(String stackTraceInfo) {
        String msg = "ANR 发生！主线程堆栈已捕获。";
        Log.e("SDK_ANR", msg);
        Log.e("SDK_ANR", stackTraceInfo);
    }
// ==========================================================

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}