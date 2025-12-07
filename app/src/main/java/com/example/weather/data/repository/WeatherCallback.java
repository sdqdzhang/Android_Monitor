package com.example.weather.data.repository;

import com.example.weather.data.model.WeatherResponse;

/**
 * 异步获取天气数据的回调接口。
 * 用于在 WeatherRepository 完成网络请求后，将结果通知给调用方（通常是 ViewModel）。
 */
public interface WeatherCallback {
    /**
     * 数据获取成功时调用
     * @param response 包含完整天气信息的 WeatherResponse 对象
     */
    void onSuccess(WeatherResponse response);

    /**
     * 数据获取失败时调用
     * @param message 错误信息
     */
    void onError(String message);
}