package com.dovaogedot.kmdb.configuration.rate_limiter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Limits amount of request a client can make in a given time window.
 */
@Component
public class RateLimitingFilter implements Filter {

    @Autowired
    private ObjectProvider<RateLimiter> rateLimiterProvider;
    
    /**
     * Rate limiter for each client ip address.
     */
    private final Map<String, RateLimiter> rateLimiterForIp = new ConcurrentHashMap<>();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        var httpRequest = (HttpServletRequest) request;
        var httpResponse = (HttpServletResponse) response;

        var clientIpAddress = httpRequest.getRemoteAddr();

        rateLimiterForIp.putIfAbsent(clientIpAddress, rateLimiterProvider.getObject());
        var tokenBucket = rateLimiterForIp.get(clientIpAddress);

        if (!tokenBucket.allows()) {
            httpResponse.sendError(HttpStatus.TOO_MANY_REQUESTS.value(), "Please try again later");
            return;
        }

        chain.doFilter(request, response);
    }

}