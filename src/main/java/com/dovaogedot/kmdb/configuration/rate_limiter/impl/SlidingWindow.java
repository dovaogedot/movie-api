package com.dovaogedot.kmdb.configuration.rate_limiter.impl;

import java.util.LinkedList;
import java.util.Queue;

import com.dovaogedot.kmdb.configuration.rate_limiter.RateLimiter;

/**
 * Allows a certain amount of tokens to be used in a time span that ends at the time of request.
 */
public class SlidingWindow implements RateLimiter {
    
    private final int capacity;
    private final long windowSize;
    private final Queue<Long> requestTimes;
    
    public SlidingWindow(int capacity, long windowSizeInSeconds) {
        this.capacity = capacity;
        this.windowSize = windowSizeInSeconds * 1000;
        this.requestTimes = new LinkedList<>();
    }
    
    @Override
    public boolean allows() {
        var now = System.currentTimeMillis();
        var startTime = now - windowSize;

        while (!requestTimes.isEmpty() && requestTimes.peek() <= startTime) {
            requestTimes.poll();
        }
        
        if (requestTimes.size() >= capacity) {
            return false;
        }
        
        requestTimes.add(now);
        return true;
    }

}
