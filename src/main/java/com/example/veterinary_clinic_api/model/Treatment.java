
package com.example.veterinary_clinic_api.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "treatmentType"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Vaccination.class, name = "VACCINATION"),
        @JsonSubTypes.Type(value = Surgery.class, name = "SURGERY"),
        @JsonSubTypes.Type(value = CheckUp.class, name = "CHECKUP")
})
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
