package com.example.interview.controller;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    // [NEW FIELD] Use debug logging because health checks can run frequently.
    private static final Logger log = LoggerFactory.getLogger(HealthController.class);

    // [EXISTING - MODIFIED] Record that the health endpoint handled the request.
    @GetMapping("/health")
    public Map<String, String> health() {
        log.debug("GET /health returned HTTP 200");
        return Map.of("status", "ok");
    }
}
