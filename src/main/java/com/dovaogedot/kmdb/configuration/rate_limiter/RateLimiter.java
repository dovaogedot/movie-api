package com.dovaogedot.kmdb.configuration.rate_limiter;

/**
 * Interface for rate limiting.
 */
public interface RateLimiter {
    
    /**
     * Returns whether a request is allowed.
     */
    boolean allows();

}
