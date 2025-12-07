package com.example.monitor_sdk;

import android.os.Handler;
import android.os.Looper;

public class AnrMonitor extends Thread {
    private static final int ANR_THRESHOLD_MS = 5000;//ms,5秒

    private final Handler mMainHandler = new Handler(Looper.getMainLooper());
    private final PerformanceListener mListener;
    private volatile boolean mShouldStop = false;

    // 主线程任务是否响应的标记
    private volatile boolean mIsMainThreadResponding = true;

    // 投递给主线程的任务
    private final Runnable mTicker = () -> mIsMainThreadResponding = true;

    public AnrMonitor(PerformanceListener listener) {
        super("ANR_WatchDog_Thread"); // 命名线程方便调试
        this.mListener = listener;
    }

    @Override
    public void run() {
        while (!mShouldStop) {
            mIsMainThreadResponding = false;
            mMainHandler.post(mTicker); // 投递任务

            try {
                // 等待超时时间，看主线程是否将 mIsMainThreadResponding 置为 true
                Thread.sleep(ANR_THRESHOLD_MS);
            } catch (InterruptedException e) {
                // 线程被中断，退出循环
                break;
            }

            // 唤醒后检查
            if (!mIsMainThreadResponding) {
                // 主线程没有在 ANR_THRESHOLD_MS 内处理 Ticker，发生卡顿/ANR

                // 1. 抓取主线程堆栈
                StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                StringBuilder stackTraceInfo = new StringBuilder("ANR Detected! Main Thread Stack:\n");
                for (StackTraceElement element : stackTrace) {
                    stackTraceInfo.append(element.toString()).append("\n");
                }

                // 2. 通知回调
                mListener.onAnrDetected(stackTraceInfo.toString());
            }
            // 无论是否卡顿，都继续下一轮检测
        }
    }

    public void start() {
        super.start();
    }

    public void shutdown() {
        mShouldStop = true;
        interrupt(); // 中断 sleep
    }
}