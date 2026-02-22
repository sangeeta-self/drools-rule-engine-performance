package com.insurance.pricing.controller;

import com.insurance.pricing.model.Policy;
import com.insurance.pricing.service.PricingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

/*-
 * PricingController
 * -----------------------------------------------------------------------------
 * REST controller exposing pricing calculation endpoints.
 *
 * RESPONSIBILITY:
 *  - Accept pricing facts
 *  - Delegate rule execution to PricingEngine
 *  - Return computed pricing summary
 *
 * NON-RESPONSIBILITIES:
 *  - No validation of product eligibility
 *  - No persistence
 *  - No partner authorization
 *
 * DESIGN:
 *  - State less
 *  - Deterministic
 *  - High-throughput friendly
 */
@Slf4j
@RestController
@RequestMapping("/pricing")
public class PricingController {


    private final PricingService pricingService;

    public PricingController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @PostMapping("/calculate")
    public Policy calculate(@RequestBody Policy policy) {
        return pricingService.calculate(policy);
    }
}
