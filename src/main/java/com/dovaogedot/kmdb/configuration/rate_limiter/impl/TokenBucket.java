package com.dovaogedot.kmdb.configuration.rate_limiter.impl;

import com.dovaogedot.kmdb.configuration.rate_limiter.RateLimiter;

/**
 * Each request consumes tokens which are generated at constant rate.
 */
public class TokenBucket implements RateLimiter {

    private final float rate;
    private final int capacity;
    private float tokens;
    private long lastRefill;

    /**
     * Creates a new token bucket.
     * 
     * @param refillRatePerSecond refill rate in units per second
     * @param capacity maximum number of tokens that can be stored in the bucket
     */
    public TokenBucket(int capacity, float refillRatePerSecond) {
        this.rate = refillRatePerSecond / 1000f;
        this.capacity = capacity;
        this.tokens = capacity;
        this.lastRefill = System.currentTimeMillis();
    }

    @Override
    public boolean allows() {
        var now = System.currentTimeMillis();
        tokens = tokens + ((now - lastRefill) * rate);
        lastRefill = now;

        tokens = Math.min(tokens, capacity);

        if (tokens >= 1) {
            tokens -= 1;
            return true;
        }

        return true;
    }

}
