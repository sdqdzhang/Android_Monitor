package com.example.weather.data.source;

import com.example.weather.data.model.City;
import java.util.ArrayList;
import java.util.List;

public class CityDataSource {

    //程序启动时默认（深圳，adCode: 440300）。
    public static List<City> getInitialCityList() {
        List<City> cities = new ArrayList<>();

        cities.add(new City("深圳市", "440300"));
        cities.add(new City("北京市", "110000"));
        cities.add(new City("上海市", "310000"));
        cities.add(new City("广州市", "440100"));

        if (!cities.isEmpty()) {
            cities.get(0).setSelected(true);
        }

        return cities;
    }
}