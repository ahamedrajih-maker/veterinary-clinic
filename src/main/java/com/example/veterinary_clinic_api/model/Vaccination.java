
package com.example.veterinary_clinic_api.model;

public class Vaccination extends Treatment {

    private String vaccineName;

    public Vaccination(Long treatmentId, String description,
                       double baseCost, String vaccineName) {

        super(treatmentId, description, baseCost);
        this.vaccineName = vaccineName;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    @Override
    public double calculateCost() {
        return getBaseCost() + 500.0;
    }
}
