
package com.example.veterinary_clinic_api.model;

import java.time.LocalDateTime;

public class Appointment {

    private Long appointmentId;
    private Long petId;
    private Long vetId;
    private LocalDateTime appointmentDateTime;
    private String type;
    private String status;

    public Appointment(Long appointmentId, Long petId, Long vetId,
                       LocalDateTime appointmentDateTime,
                       String type, String status) {
        this.appointmentId = appointmentId;
        this.petId = petId;
        this.vetId = vetId;
        this.appointmentDateTime = appointmentDateTime;
        this.type = type;
        this.status = status;
    }

    public Long getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Long getPetId() {
        return petId;
    }

    public void setPetId(Long petId) {
        this.petId = petId;
    }

    public Long getVetId() {
        return vetId;
    }

    public void setVetId(Long vetId) {
        this.vetId = vetId;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
