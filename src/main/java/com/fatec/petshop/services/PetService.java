package com.fatec.petshop.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.petshop.dtos.PetRequest;
import com.fatec.petshop.dtos.PetResponse;
import com.fatec.petshop.entities.Dono;
import com.fatec.petshop.entities.Pet;
import com.fatec.petshop.mappers.PetMapper;
import com.fatec.petshop.repositories.DonoRepository;
import com.fatec.petshop.repositories.PetRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PetService {
    @Autowired
    private PetRepository petRepository;

    @Autowired
    private DonoRepository donoRepository;

    public List<PetResponse> getPets(){
        return petRepository.findAll()
                             .stream()
                             .map(PetMapper::toDto)
                             .toList();
    }

    public PetResponse getPet(long id){
        return petRepository.findById(id)
                            .map(PetMapper::toDto)
                            .orElseThrow(() -> new EntityNotFoundException("Pet não encontrado!"));
    }

    public PetResponse savePet(PetRequest request){
        Pet pet = PetMapper.toEntity(request);

        if(request.donoIds() != null && !request.donoIds().isEmpty()){
            Set<Dono> donos = new HashSet<>();

            for (Long donoId : request.donoIds()) {
                Dono dono = donoRepository.findById(donoId)
                            .orElseThrow(() -> new EntityNotFoundException("Dono não encontrado!"));
                
                donos.add(dono);
            }

            pet.setDonos(donos);
        }

        pet = petRepository.save(pet);
        return PetMapper.toDto(pet);
    }

    public void deletePet(long id){
        if(petRepository.existsById(id)){
            petRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Pet não encontrado!");
        }
    }
}
