
package com.example.veterinary_clinic_api.repository;

import com.example.veterinary_clinic_api.model.Pet;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class InMemoryPetRepository implements PetRepository {

    private final Map<Long, Pet> pets = new HashMap<>();

    @Override
    public Pet save(Pet pet) {
        pets.put(pet.getPetId(), pet);
        return pet;
    }

    @Override
    public Optional<Pet> findById(Long petId) {
        return Optional.ofNullable(pets.get(petId));
    }

    @Override
    public List<Pet> findAll() {
        return new ArrayList<>(pets.values());
    }

    @Override
    public List<Pet> findByOwnerId(Long ownerId) {
        return pets.values()
                .stream()
                .filter(pet -> pet.getOwnerId().equals(ownerId))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long petId) {
        pets.remove(petId);
    }
}
