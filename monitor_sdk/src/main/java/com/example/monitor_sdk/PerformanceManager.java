package com.example.monitor_sdk;

public class PerformanceManager {
    private static final PerformanceManager INSTANCE = new PerformanceManager();

    private FpsMonitor fpsMonitor;
    private AnrMonitor anrMonitor;

    private boolean isInitialized = false;

    private PerformanceManager() {
        // 私有构造函数，确保单例
    }

    public static PerformanceManager getInstance() {
        return INSTANCE;
    }

    /**
     * 初始化 SDK
     */
    public void init(PerformanceConfig config) {
        if (isInitialized) {
            System.err.println("PerformanceManager already initialized.");
            return;
        }

        System.out.println("PerformanceManager initializing...");

        if (config.enableFps) {
            fpsMonitor = new FpsMonitor(config.listener);
            fpsMonitor.start();
            System.out.println("FPS Monitor started.");
        }

        if (config.enableAnr) {
            anrMonitor = new AnrMonitor(config.listener);
            anrMonitor.start();
            System.out.println("ANR Monitor started.");
        }

        isInitialized = true;
    }

    // 可选：提供停止所有监控的方法
    public void stop() {
        if (fpsMonitor != null) {
            fpsMonitor.stop();
        }
        if (anrMonitor != null) {
            anrMonitor.shutdown();
        }
        isInitialized = false;
        System.out.println("PerformanceManager stopped.");
    }
}