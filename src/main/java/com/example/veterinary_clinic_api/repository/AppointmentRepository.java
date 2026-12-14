
package com.example.veterinary_clinic_api.repository;

import com.example.veterinary_clinic_api.model.Appointment;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Appointment save(Appointment appointment);

    Optional<Appointment> findById(Long appointmentId);

    List<Appointment> findAll();

    List<Appointment> findByVetId(Long vetId);

    List<Appointment> findByPetId(Long petId);

    List<Appointment> findByVetIdAndAppointmentDateTime(
            Long vetId, LocalDateTime dateTime);

    void deleteById(Long appointmentId);
}
