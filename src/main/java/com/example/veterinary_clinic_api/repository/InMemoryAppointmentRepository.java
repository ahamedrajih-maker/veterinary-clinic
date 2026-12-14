
package com.example.veterinary_clinic_api.repository;

import com.example.veterinary_clinic_api.model.Appointment;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class InMemoryAppointmentRepository
        implements AppointmentRepository {

    private final Map<Long, Appointment> appointments =
            new HashMap<>();

    @Override
    public Appointment save(Appointment appointment) {
        appointments.put(
                appointment.getAppointmentId(), appointment);
        return appointment;
    }

    @Override
    public Optional<Appointment> findById(Long appointmentId) {
        return Optional.ofNullable(
                appointments.get(appointmentId));
    }

    @Override
    public List<Appointment> findAll() {
        return new ArrayList<>(appointments.values());
    }

    @Override
    public List<Appointment> findByVetId(Long vetId) {
        return appointments.values()
                .stream()
                .filter(a -> a.getVetId().equals(vetId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Appointment> findByPetId(Long petId) {
        return appointments.values()
                .stream()
                .filter(a -> a.getPetId().equals(petId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Appointment> findByVetIdAndAppointmentDateTime(
            Long vetId, LocalDateTime dateTime) {

        return appointments.values()
                .stream()
                .filter(a -> a.getVetId().equals(vetId)
                        && a.getAppointmentDateTime().equals(dateTime))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long appointmentId) {
        appointments.remove(appointmentId);
    }
}
