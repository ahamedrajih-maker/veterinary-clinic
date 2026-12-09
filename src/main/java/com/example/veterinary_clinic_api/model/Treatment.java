
package com.example.veterinary_clinic_api.model;

public abstract class Treatment {

    private Long treatmentId;
    private String description;
    private double baseCost;

    public Treatment(Long treatmentId, String description,
                     double baseCost) {
        this.treatmentId = treatmentId;
        this.description = description;
        this.baseCost = baseCost;
    }

    public Long getTreatmentId() {
        return treatmentId;
    }

    public String getDescription() {
        return description;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public abstract double calculateCost();
}
