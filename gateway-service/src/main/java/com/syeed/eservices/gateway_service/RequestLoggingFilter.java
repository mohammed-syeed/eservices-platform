package com.syeed.eservices.gateway_service;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.*;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);
    private static final String TRACE = "X-Trace-Id";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {
        // 1. Reuse the caller's trace ID, or create a new short one
        String traceId = Optional.ofNullable(request.getHeader(TRACE))
                .orElse(UUID.randomUUID().toString().substring(0, 8));
        long start = System.currentTimeMillis();
        response.setHeader(TRACE, traceId);              // 2. send it back to the caller

        try {
            chain.doFilter(new TraceRequest(request, traceId), response);   // 3. pass it on to the service
        } finally {
            long ms = System.currentTimeMillis() - start;                   // 4. log the visit
            log.info("[trace={}] {} {} -> {} ({} ms)", traceId,
                    request.getMethod(), request.getRequestURI(), response.getStatus(), ms);
        }
    }

    // Adds the X-Trace-Id header to the request that goes to the downstream service
    static class TraceRequest extends HttpServletRequestWrapper {
        private final String traceId;
        TraceRequest(HttpServletRequest request, String traceId) { super(request); this.traceId = traceId; }

        @Override public String getHeader(String name) {
            return TRACE.equalsIgnoreCase(name) ? traceId : super.getHeader(name);
        }
        @Override public Enumeration<String> getHeaders(String name) {
            return TRACE.equalsIgnoreCase(name) ? Collections.enumeration(List.of(traceId)) : super.getHeaders(name);
        }
        @Override public Enumeration<String> getHeaderNames() {
            List<String> names = Collections.list(super.getHeaderNames());
            if (names.stream().noneMatch(TRACE::equalsIgnoreCase)) names.add(TRACE);
            return Collections.enumeration(names);
        }
    }
}