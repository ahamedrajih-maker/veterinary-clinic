
package com.example.veterinary_clinic_api.repository;

import com.example.veterinary_clinic_api.model.Owner;

import java.util.List;
import java.util.Optional;

public interface OwnerRepository {

    Owner save(Owner owner);

    Optional<Owner> findById(Long ownerId);

    List<Owner> findAll();

    void deleteById(Long ownerId);
}
