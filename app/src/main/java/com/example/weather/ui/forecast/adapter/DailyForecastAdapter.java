package com.example.weather.ui.forecast.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weather.R;
import com.example.weather.data.model.WeatherCast;

import java.util.List;
import java.util.Locale;

public class DailyForecastAdapter extends RecyclerView.Adapter<DailyForecastAdapter.ForecastViewHolder> {

    private List<WeatherCast> forecastList;

    public DailyForecastAdapter(List<WeatherCast> forecastList) {
        this.forecastList = forecastList;
    }


    public void updateForecastList(List<WeatherCast> newForecastList) {
        this.forecastList = newForecastList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ForecastViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_daily_forecast, parent, false);
        return new ForecastViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ForecastViewHolder holder, int position) {
        WeatherCast cast = forecastList.get(position);

        String dayWeather = cast.getDayweather();

        holder.dayOfWeek.setText(getWeekString(position, cast.getWeek()));

        holder.weatherText.setText(dayWeather);

        int iconResId = getWeatherIconResourceByChar(dayWeather);
        holder.weatherIcon.setImageResource(iconResId);

        holder.maxTemp.setText(String.format(Locale.getDefault(), "%s°", cast.getDaytemp()));

        holder.minTemp.setText(String.format(Locale.getDefault(), "%s°", cast.getNighttemp()));
    }

    private int getWeatherIconResourceByChar(String weatherText) {
        if (weatherText == null || weatherText.isEmpty()) {
            return R.drawable.ic_sun;
        }

        final int ICON_DEFAULT = R.drawable.ic_sun;

        for (int i = 0; i < weatherText.length(); i++) {
            char c = weatherText.charAt(i);
            //根据第一个检索到的关键字来匹配
            switch (c) {
                case '雨':
                    return R.drawable.ic_rain;
                case '雪':
                    return R.drawable.ic_snow;
                case '雾':
                    return R.drawable.ic_fog;
                case '霾':
                    return R.drawable.ic_haze;
                case '沙':
                    return R.drawable.ic_sand;
                case '风':
                    return R.drawable.ic_wind;
                case '云':
                    return R.drawable.ic_cloud;
                case '阴':
                    return R.drawable.ic_heavy_cloud;
                case '晴':
                    return R.drawable.ic_sun;
            }
        }

        // 如果遍历完所有字符都没有匹配到，则返回默认图标sun
        return ICON_DEFAULT;
    }

     //第一条数据设为“今天”
    private String getWeekString(int position, String weekApiValue) {
        if (position == 0) {
            return "今天";
        }
        try {
            int weekNum = Integer.parseInt(weekApiValue);
            String[] weeks = {"", "周一", "周二", "周三", "周四", "周五", "周六", "周日"};
            if (weekNum >= 1 && weekNum <= 7) {
                return weeks[weekNum];
            }
        } catch (NumberFormatException e) {
            //忽略格式错误
        }
        return "未知";
    }

    @Override
    public int getItemCount() {
        return forecastList.size();
    }

    public static class ForecastViewHolder extends RecyclerView.ViewHolder {
        final TextView dayOfWeek;
        final ImageView weatherIcon;
        final TextView weatherText;
        final TextView maxTemp;
        final TextView minTemp;


        public ForecastViewHolder(@NonNull View itemView) {
            super(itemView);
            dayOfWeek = itemView.findViewById(R.id.tv_day_of_week);
            weatherIcon = itemView.findViewById(R.id.iv_weather_icon);
            weatherText = itemView.findViewById(R.id.tv_weather_desc);
            maxTemp = itemView.findViewById(R.id.tv_max_temp);
            minTemp = itemView.findViewById(R.id.tv_min_temp);

        }
    }
}