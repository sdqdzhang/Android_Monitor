package com.example.monitor_sdk;

import android.view.Choreographer;
import java.util.concurrent.TimeUnit;

public class FpsMonitor {
    // 60fps 对应的帧间隔时间，单位：纳秒
    private static final long FRAME_INTERVAL_NANOS = TimeUnit.MILLISECONDS.toNanos(16);

    private long mLastFrameTimeNanos = 0;
    private final PerformanceListener mListener;

    private final Choreographer.FrameCallback mFrameCallback = new Choreographer.FrameCallback() {
        @Override
        public void doFrame(long frameTimeNanos) {
            if (mLastFrameTimeNanos > 0) {
                // 计算实际帧间隔
                long actualInterval = frameTimeNanos - mLastFrameTimeNanos;

                // 计算理论上应该渲染的帧数
                int droppedFrames = (int) (actualInterval / FRAME_INTERVAL_NANOS);

                // 只要超过 1 帧的间隔，就判定为丢帧/卡顿
                if (droppedFrames > 1) {
                    // droppedFrames - 1 才是实际丢弃的帧数
                    mListener.onFpsDrop(droppedFrames - 1);
                }
            }
            mLastFrameTimeNanos = frameTimeNanos;

            // 循环注册下一帧回调
            Choreographer.getInstance().postFrameCallback(this);
        }
    };

    public FpsMonitor(PerformanceListener listener) {
        this.mListener = listener;
    }

    public void start() {
        mLastFrameTimeNanos = 0; // 重置时间，防止第一次启动就报错
        Choreographer.getInstance().postFrameCallback(mFrameCallback);
    }

    public void stop() {
        Choreographer.getInstance().removeFrameCallback(mFrameCallback);
    }
}