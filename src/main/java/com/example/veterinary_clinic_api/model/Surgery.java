
package com.example.veterinary_clinic_api.model;

public class Surgery extends Treatment {

    private String surgeryType;

    public Surgery(Long treatmentId, String description,
                   double baseCost, String surgeryType) {

        super(treatmentId, description, baseCost);
        this.surgeryType = surgeryType;
    }

    public String getSurgeryType() {
        return surgeryType;
    }

    public void setSurgeryType(String surgeryType) {
        this.surgeryType = surgeryType;
    }

    @Override
    public double calculateCost() {
        return getBaseCost() + 5000.0;
    }
}
