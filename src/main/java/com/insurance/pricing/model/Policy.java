package com.insurance.pricing.model;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Builder
@Data
@Getter
@Setter
public class Policy {

    private int age;
    private boolean smoker;
    private String cityTier;
    private double basePremium = 5000;
    private double finalPremium;
}
