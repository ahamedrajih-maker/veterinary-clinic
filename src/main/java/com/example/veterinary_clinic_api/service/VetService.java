
package com.example.veterinary_clinic_api.service;

import com.example.veterinary_clinic_api.model.Vet;
import com.example.veterinary_clinic_api.repository.VetRepository;
import com.example.veterinary_clinic_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VetService {

    private final VetRepository vetRepository;

    public VetService(VetRepository vetRepository) {
        this.vetRepository = vetRepository;
    }

    // Create a veterinarian
    public Vet createVet(Vet vet) {
        return vetRepository.save(vet);
    }

    // Get veterinarian by ID
    public Vet getVetById(Long vetId) {
        return vetRepository.findById(vetId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Veterinarian not found with ID: " + vetId
                        ));
    }


    public Vet updateVet(Long vetId, Vet updatedVet) {

        Vet existingVet = getVetById(vetId);

        existingVet.setName(updatedVet.getName());
        existingVet.setSpecialization(updatedVet.getSpecialization());
        existingVet.setPhone(updatedVet.getPhone());
        existingVet.setEmail(updatedVet.getEmail());

        return vetRepository.save(existingVet);
    }


    // Get all veterinarians
    public List<Vet> getAllVets() {
        return vetRepository.findAll();
    }

    // Delete veterinarian
    public void deleteVet(Long vetId) {

        getVetById(vetId);

        vetRepository.deleteById(vetId);
    }
}
