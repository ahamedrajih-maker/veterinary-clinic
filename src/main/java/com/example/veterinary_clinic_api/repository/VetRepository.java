
package com.example.veterinary_clinic_api.repository;

import com.example.veterinary_clinic_api.model.Vet;

import java.util.List;
import java.util.Optional;

public interface VetRepository {

    Vet save(Vet vet);

    Optional<Vet> findById(Long vetId);

    List<Vet> findAll();

    void deleteById(Long vetId);
}
