package com.dovaogedot.kmdb.configuration.rate_limiter;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import com.dovaogedot.kmdb.configuration.rate_limiter.impl.FixedWindow;
import com.dovaogedot.kmdb.configuration.rate_limiter.impl.SlidingWindow;
import com.dovaogedot.kmdb.configuration.rate_limiter.impl.TokenBucket;

@Configuration
public class RateLimiterConfiguration {
    
    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public RateLimiter tokenBucket() {
        return new TokenBucket(5, 1);
    }
    
    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public RateLimiter fixedWindow() {
        return new FixedWindow(5, 5);
    }
    
    @Primary
    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public RateLimiter composed() {
        return new SlidingWindow(10, 10);
    }
}
