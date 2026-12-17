
package com.example.veterinary_clinic_api.service;

import com.example.veterinary_clinic_api.model.Appointment;
import com.example.veterinary_clinic_api.repository.AppointmentRepository;
import com.example.veterinary_clinic_api.exception.InvalidAppointmentException;
import com.example.veterinary_clinic_api.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentRule appointmentRule;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            AppointmentRule appointmentRule) {

        this.appointmentRepository = appointmentRepository;
        this.appointmentRule = appointmentRule;
    }

    // Create an appointment with booking rules
    public Appointment createAppointment(Appointment appointment) {

        // Check whether appointment date and time are provided
        if (appointment.getAppointmentDateTime() == null) {
            throw new InvalidAppointmentException(
                    "Appointment date and time are required");
        }

        // Rule 1: Appointment must be in the future
        if (!appointment.getAppointmentDateTime().isAfter(
                LocalDateTime.now())) {

            throw new InvalidAppointmentException(
                    "Appointment must be scheduled in the future");
        }

        // Find appointments for the same veterinarian and time
        List<Appointment> existingAppointments =
                appointmentRepository.findByVetIdAndAppointmentDateTime(
                        appointment.getVetId(),
                        appointment.getAppointmentDateTime()
                );

        // Apply the selected appointment variant rule
        appointmentRule.applyRule(appointment, existingAppointments);

        // Set the new appointment status
        appointment.setStatus("SCHEDULED");

        // Save displaced appointments
        for (Appointment existing : existingAppointments) {

            if ("DISPLACED".equalsIgnoreCase(existing.getStatus())) {
                appointmentRepository.save(existing);
            }
        }

        return appointmentRepository.save(appointment);
    }

    // Get appointment by ID
    public Appointment getAppointmentById(Long appointmentId) {
        return appointmentRepository.findById(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Appointment not found with ID: " + appointmentId
                        ));
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // Get appointments by veterinarian ID
    public List<Appointment> getAppointmentsByVetId(Long vetId) {
        return appointmentRepository.findByVetId(vetId);
    }

    // Get appointments by pet ID
    public List<Appointment> getAppointmentsByPetId(Long petId) {
        return appointmentRepository.findByPetId(petId);
    }

    // Delete appointment
    public void deleteAppointment(Long appointmentId) {

        getAppointmentById(appointmentId);

        appointmentRepository.deleteById(appointmentId);
    }
}
