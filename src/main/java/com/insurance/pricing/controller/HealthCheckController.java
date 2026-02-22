package com.insurance.pricing.controller;

import java.time.Instant;
import java.util.Map;

import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.StatelessKieSession;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

/*-
 * HealthController
 * -----------------------------------------------------------------------------
 * Health check endpoint for Pricing Engine Service.
 *
 * PURPOSE:
 *  - Used by load balancers, Kubernetes, and monitoring tools
 *  - Confirms application is running and Drools is initialized
 *
 * DESIGN:
 *  - No rule execution
 *  - No database access
 *  - Constant time response
 */
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/health", produces = MediaType.APPLICATION_JSON_VALUE)
public class HealthCheckController {

    private final KieSession kieSession;

    @GetMapping
    public ResponseEntity<Map<String, Object>> health() {

	boolean droolsReady = kieSession != null;
	return ResponseEntity.ok(Map.of("status", droolsReady ? "UP" : "DOWN", "PricingService", "pricing-engine", "drools",
		droolsReady ? "READY" : "NOT_INITIALIZED", "timestamp", Instant.now().toString()));
    }

}
