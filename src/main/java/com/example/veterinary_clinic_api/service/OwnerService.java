
package com.example.veterinary_clinic_api.service;

import com.example.veterinary_clinic_api.model.Owner;
import com.example.veterinary_clinic_api.repository.OwnerRepository;
import com.example.veterinary_clinic_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OwnerService {

    private final OwnerRepository ownerRepository;

    public OwnerService(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    public Owner createOwner(Owner owner) {
        return ownerRepository.save(owner);
    }

    public Owner getOwnerById(Long ownerId) {
        return ownerRepository.findById(ownerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Owner not found with ID: " + ownerId
                        ));
    }

    public List<Owner> getAllOwners() {
        return ownerRepository.findAll();
    }

    public void deleteOwner(Long ownerId) {

        getOwnerById(ownerId);

        ownerRepository.deleteById(ownerId);
    }


    public Owner updateOwner(Long ownerId, Owner updatedOwner) {

        Owner existingOwner = getOwnerById(ownerId);

        existingOwner.setName(updatedOwner.getName());
        existingOwner.setPhone(updatedOwner.getPhone());
        existingOwner.setEmail(updatedOwner.getEmail());
        existingOwner.setAddress(updatedOwner.getAddress());

        return ownerRepository.save(existingOwner);
    }


}
