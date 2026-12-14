
package com.example.veterinary_clinic_api.repository;

import com.example.veterinary_clinic_api.model.Vet;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryVetRepository implements VetRepository {

    private final Map<Long, Vet> vets = new HashMap<>();

    @Override
    public Vet save(Vet vet) {
        vets.put(vet.getVetId(), vet);
        return vet;
    }

    @Override
    public Optional<Vet> findById(Long vetId) {
        return Optional.ofNullable(vets.get(vetId));
    }

    @Override
    public List<Vet> findAll() {
        return new ArrayList<>(vets.values());
    }

    @Override
    public void deleteById(Long vetId) {
        vets.remove(vetId);
    }
}
