
package com.example.veterinary_clinic_api.repository;

import com.example.veterinary_clinic_api.model.Pet;

import java.util.List;
import java.util.Optional;

public interface PetRepository {

    Pet save(Pet pet);

    Optional<Pet> findById(Long petId);

    List<Pet> findAll();

    List<Pet> findByOwnerId(Long ownerId);

    void deleteById(Long petId);
}
