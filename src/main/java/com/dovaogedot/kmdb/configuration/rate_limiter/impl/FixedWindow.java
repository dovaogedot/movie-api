package com.dovaogedot.kmdb.configuration.rate_limiter.impl;

import com.dovaogedot.kmdb.configuration.rate_limiter.RateLimiter;

/**
 * Fixed window alhorithm gives a certain amount of tokens to be used in a specified time window.
 */
public class FixedWindow implements RateLimiter {

    private final long windowSize;
    private final int capacity;
    private long windowStart;
    private int tokens;

    public FixedWindow(int capacity, long windowSizeInSeconds) {
        this.windowSize = windowSizeInSeconds * 1000;
        this.capacity = capacity;
        this.tokens = capacity;
        this.windowStart = System.currentTimeMillis();
    }

    @Override
    public boolean allows() {
        var now = System.currentTimeMillis();
        var elapsed = now - windowStart;

        if (elapsed >= windowSize) {
            tokens = capacity;
            windowStart = now;
        }

        if (tokens >= 1) {
            tokens -= 1;
            return true;
        }

        return false;
    }
    
}
