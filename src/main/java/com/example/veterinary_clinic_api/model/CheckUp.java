
package com.example.veterinary_clinic_api.model;

public class CheckUp extends Treatment {

    private String checkUpType;

    public CheckUp(Long treatmentId, String description,
                   double baseCost, String checkUpType) {

        super(treatmentId, description, baseCost);
        this.checkUpType = checkUpType;
    }

    public String getCheckUpType() {
        return checkUpType;
    }

    public void setCheckUpType(String checkUpType) {
        this.checkUpType = checkUpType;
    }

    @Override
    public double calculateCost() {
        return getBaseCost() + 1000.0;
    }
}
