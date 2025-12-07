package com.example.weather.network;

import com.example.weather.data.model.WeatherResponse;
import com.example.weather.util.Constants;
import com.google.gson.Gson;
import java.io.IOException;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class AmapWeatherService {

    private final OkHttpClient client;
    private final Gson gson;

    // 预报天气 Mock 数据 (extensions=all)
    private static final String MOCK_SHENZHEN_FORECAST_JSON =
            "{\"status\":\"1\",\"count\":\"1\",\"info\":\"OK\",\"infocode\":\"10000\",\"forecasts\":[{\"city\":\"深圳市\",\"adcode\":\"440300\",\"province\":\"广东\",\"reporttime\":\"2025-12-03 17:30:52\",\"casts\":[{\"date\":\"2025-12-03\",\"week\":\"3\",\"dayweather\":\"多云\",\"nightweather\":\"多云\",\"daytemp\":\"21\",\"nighttemp\":\"17\",\"daywind\":\"北\",\"nightwind\":\"北\",\"daypower\":\"1-3\",\"nightpower\":\"1-3\",\"daytemp_float\":\"21.0\",\"nighttemp_float\":\"17.0\"},{\"date\":\"2025-12-04\",\"week\":\"4\",\"dayweather\":\"多云\",\"nightweather\":\"多云\",\"daytemp\":\"22\",\"nighttemp\":\"16\",\"daywind\":\"北\",\"nightwind\":\"北\",\"daypower\":\"1-3\",\"nightpower\":\"1-3\",\"daytemp_float\":\"22.0\",\"nighttemp_float\":\"16.0\"},{\"date\":\"2025-12-05\",\"week\":\"5\",\"dayweather\":\"晴\",\"nightweather\":\"晴\",\"daytemp\":\"23\",\"nighttemp\":\"15\",\"daywind\":\"北\",\"nightwind\":\"北\",\"daypower\":\"1-3\",\"nightpower\":\"1-3\",\"daytemp_float\":\"23.0\",\"nighttemp_float\":\"15.0\"},{\"date\":\"2025-12-06\",\"week\":\"6\",\"dayweather\":\"晴\",\"nightweather\":\"晴\",\"daytemp\":\"24\",\"nighttemp\":\"16\",\"daywind\":\"北\",\"nightwind\":\"北\",\"daypower\":\"1-3\",\"nightpower\":\"1-3\",\"daytemp_float\":\"24.0\",\"nighttemp_float\":\"16.0\"}]}]}";

    // 实时天气 Mock JSON (extensions=base)
    private static final String MOCK_SHENZHEN_LIVE_JSON =
            "{\"status\":\"1\",\"count\":\"1\",\"info\":\"OK\",\"infocode\":\"10000\",\"lives\":[{\"province\":\"广东\",\"city\":\"深圳市\",\"adcode\":\"440300\",\"weather\":\"阴\",\"temperature\":\"19\",\"winddirection\":\"东北\",\"windpower\":\"≤3\",\"humidity\":\"62\",\"reporttime\":\"2025-12-04 11:00:17\",\"temperature_float\":\"19.0\",\"humidity_float\":\"62.0\"}]}";


    public AmapWeatherService() {
        this.client = new OkHttpClient();
        this.gson = new Gson();
    }


    private WeatherResponse parseMockForecast() {
        try {
            System.out.println("使用 Mock 预报数据 (深圳) 进行返回...");
            return gson.fromJson(MOCK_SHENZHEN_FORECAST_JSON, WeatherResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    private WeatherResponse parseMockLive() {
        try {
            System.out.println("使用 Mock 实时数据 (深圳) 进行返回...");
            return gson.fromJson(MOCK_SHENZHEN_LIVE_JSON, WeatherResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public WeatherResponse getForecastWeather(String adCode) {
        return executeRequest(adCode, Constants.AMAP_WEATHER_EXTENSIONS, this::parseMockForecast);
    }

    public WeatherResponse getLiveWeather(String adCode) {
        return executeRequest(adCode, Constants.AMAP_WEATHER_EXTENSIONS_BASE, this::parseMockLive);
    }

    private WeatherResponse executeRequest(String adCode, String extensions, MockDataParser mockParser) {

        // 步骤 1: 检查 API Key
        if (Constants.AMAP_KEY.equals("YOUR_AMAP_API_KEY") || Constants.AMAP_KEY.isEmpty()) {
            System.err.println("WARN: API Key 未配置或为默认值，返回 Mock 数据。");
            return mockParser.parse();
        }

        String url = buildRequestUrl(adCode, extensions);

        Request request = new Request.Builder()
                .url(url)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                System.err.println("API请求失败: " + response.code() + ", 返回 Mock 数据。");
                return mockParser.parse();
            }

            String jsonString = response.body().string();
            WeatherResponse weatherResponse = gson.fromJson(jsonString, WeatherResponse.class);

            if (weatherResponse != null && "1".equals(weatherResponse.getStatus())) {
                return weatherResponse;
            } else {
                System.err.println("API返回业务失败: " + (weatherResponse != null ? weatherResponse.getInfo() : "未知错误") + ", 返回 Mock 数据。");
                return mockParser.parse();
            }

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("网络 IO 异常，返回 Mock 数据。");
            return mockParser.parse();
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("数据解析异常。");
            return null;
        }
    }

    //根据城市编码和扩展类型构造请求URL
    private String buildRequestUrl(String adCode, String extensions) {
        return Constants.AMAP_WEATHER_BASE_URL +
                "?city=" + adCode +
                "&extensions=" + extensions +
                "&key=" + Constants.AMAP_KEY;
    }

    private interface MockDataParser {
        WeatherResponse parse();
    }
}