package com.example.monitor_sdk;

public class PerformanceManager {
    private static final PerformanceManager INSTANCE = new PerformanceManager();

    private FpsMonitor fpsMonitor;
    private AnrMonitor anrMonitor;

    private boolean isInitialized = false;

    private PerformanceManager() {
    }

    public static PerformanceManager getInstance() {
        return INSTANCE;
    }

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