package com.example.weather.ui.city.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weather.R;
import com.example.weather.data.model.City;

import java.util.List;

public class CityButtonAdapter extends RecyclerView.Adapter<CityButtonAdapter.CityViewHolder> {

    private List<City> cityList;
    private final OnCityClickListener clickListener;
    public interface OnCityClickListener {
        void onCityClick(City city);
    }

    public CityButtonAdapter(List<City> cityList, OnCityClickListener clickListener) {
        this.cityList = cityList;
        this.clickListener = clickListener;
    }


    public void updateCityList(List<City> newCityList) {
        this.cityList = newCityList;
        notifyDataSetChanged(); //简单粗暴，但有效
    }

    @NonNull
    @Override
    public CityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_city_button, parent, false);
        return new CityViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CityViewHolder holder, int position) {
        City city = cityList.get(position);

        holder.cityTextView.setText(city.getCityName());

        //根据数据模型中的 isSelected 状态设置 View 的选中状态
        // item_city_button.xml 中的 selector_city_bg 会根据这个状态切换背景
        holder.cityTextView.setSelected(city.isSelected());

        holder.cityTextView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onCityClick(city);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cityList.size();
    }

    public static class CityViewHolder extends RecyclerView.ViewHolder {
        final TextView cityTextView;

        public CityViewHolder(@NonNull View itemView) {
            super(itemView);
            cityTextView = itemView.findViewById(R.id.tv_city_button);
        }
    }
}