package com.insurance.pricing.service;

import com.insurance.pricing.model.Policy;
import com.insurance.pricing.model.RiskProfile;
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

        try {
            RiskProfile riskProfile = new RiskProfile();

            session.insert(policy);
            session.insert(riskProfile);

            int fired = session.fireAllRules();
            System.out.println("Rules fired: " + fired);

            return policy;

        } finally {
            session.dispose();
        }
    }

}
