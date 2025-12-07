package com.example.monitor_sdk;

public class PerformanceConfig {
    public final boolean enableFps;
    public final boolean enableAnr;
    public final PerformanceListener listener;

    private PerformanceConfig(Builder builder) {
        this.enableFps = builder.enableFps;
        this.enableAnr = builder.enableAnr;
        this.listener = builder.listener;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private boolean enableFps = false;
        private boolean enableAnr = false;
        private PerformanceListener listener;

        public Builder setEnableFps(boolean enableFps) {
            this.enableFps = enableFps;
            return this;
        }

        public Builder setEnableAnr(boolean enableAnr) {
            this.enableAnr = enableAnr;
            return this;
        }

        public Builder setListener(PerformanceListener listener) {
            this.listener = listener;
            return this;
        }

        public PerformanceConfig build() {
            if (listener == null) {
                throw new IllegalArgumentException("PerformanceListener must be set.");
            }
            return new PerformanceConfig(this);
        }
    }
}