package com.example.monitor_sdk;

// 数据回调接口
public interface PerformanceListener {
    /**
     * 报告一次丢帧事件
     * @param droppedFrames 丢失的帧数 (>= 1)
     */
    void onFpsDrop(int droppedFrames);

    /**
     * 报告ANR事件
     * @param stackTraceInfo 主线程的堆栈信息
     */
    void onAnrDetected(String stackTraceInfo);
}