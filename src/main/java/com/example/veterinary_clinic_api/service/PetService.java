
package com.example.veterinary_clinic_api.service;

import com.example.veterinary_clinic_api.model.Pet;
import com.example.veterinary_clinic_api.repository.PetRepository;
import com.example.veterinary_clinic_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import java.util.Locale;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

import java.util.List;

@Service
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    // Create a pet
    public Pet createPet(Pet pet) {
        return petRepository.save(pet);
    }

    // Get pet by ID
    public Pet getPetById(Long petId) {
        return petRepository.findById(petId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Pet not found with ID: " + petId
                        ));
    }


    public Pet updatePet(Long petId, Pet updatedPet) {

        Pet existingPet = getPetById(petId);

        existingPet.setName(updatedPet.getName());
        existingPet.setSpecies(updatedPet.getSpecies());
        existingPet.setBreed(updatedPet.getBreed());
        existingPet.setAge(updatedPet.getAge());
        existingPet.setOwnerId(updatedPet.getOwnerId());

        return petRepository.save(existingPet);
    }

    // Search pets by name or species
    public List<Pet> searchPets(String name, String species) {

        return petRepository.findAll()
                .stream()
                .filter(pet ->
                        name == null || name.isBlank() ||
                                pet.getName().toLowerCase(Locale.ROOT)
                                        .contains(name.toLowerCase(Locale.ROOT))
                )
                .filter(pet ->
                        species == null || species.isBlank() ||
                                pet.getSpecies().equalsIgnoreCase(species)
                )
                .collect(Collectors.toList());
    }

    // Get all pets
    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    // Get pets belonging to an owner
    public List<Pet> getPetsByOwnerId(Long ownerId) {
        return petRepository.findByOwnerId(ownerId);
    }

    // Delete pet
    public void deletePet(Long petId) {

        getPetById(petId);

        petRepository.deleteById(petId);
    }

    // Generate pet summary
    public Map<String, Object> getPetSummary() {

        List<Pet> pets = petRepository.findAll();

        long totalPets = pets.size();

        double averageAge = pets.stream()
                .mapToInt(Pet::getAge)
                .average()
                .orElse(0.0);

        Map<String, Long> petsBySpecies = pets.stream()
                .collect(Collectors.groupingBy(
                        Pet::getSpecies,
                        LinkedHashMap::new,
                        Collectors.counting()
                ));

        Map<String, Object> summary = new LinkedHashMap<>();

        summary.put("totalPets", totalPets);
        summary.put("averageAge", averageAge);
        summary.put("petsBySpecies", petsBySpecies);

        return summary;
    }

}
