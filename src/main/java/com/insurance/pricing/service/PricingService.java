package com.insurance.pricing.service;

import com.insurance.pricing.model.Policy;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;


@Service
public class PricingService {

    private final KieContainer kieContainer;

    public PricingService(KieContainer kieContainer) {
        this.kieContainer = kieContainer;
    }

    public Policy calculate(Policy policy) {

        KieSession session = kieContainer.newKieSession("pricingKSession");
        session.insert(policy);
        session.fireAllRules();
        session.dispose();

        return policy;
    }

}
