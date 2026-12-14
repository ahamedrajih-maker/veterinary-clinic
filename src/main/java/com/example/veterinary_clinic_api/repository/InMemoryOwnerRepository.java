
package com.example.veterinary_clinic_api.repository;

import com.example.veterinary_clinic_api.model.Owner;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryOwnerRepository implements OwnerRepository {

    private final Map<Long, Owner> owners = new HashMap<>();

    @Override
    public Owner save(Owner owner) {
        owners.put(owner.getOwnerId(), owner);
        return owner;
    }

    @Override
    public Optional<Owner> findById(Long ownerId) {
        return Optional.ofNullable(owners.get(ownerId));
    }

    @Override
    public List<Owner> findAll() {
        return new ArrayList<>(owners.values());
    }

    @Override
    public void deleteById(Long ownerId) {
        owners.remove(ownerId);
    }
}
