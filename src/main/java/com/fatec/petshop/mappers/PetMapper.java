package com.fatec.petshop.mappers;

import java.util.stream.Collectors;

import com.fatec.petshop.dtos.PetRequest;
import com.fatec.petshop.dtos.PetResponse;
import com.fatec.petshop.entities.Pet;

public class PetMapper {
    public static Pet toEntity(PetRequest request){
        Pet pet = new Pet();

        pet.setNome(request.nome());
        pet.setRaca(request.raca());
        pet.setIdade(request.idade());
        pet.setPeso(request.peso());
        pet.setSexo(request.sexo());
        pet.setCor(request.cor());

        return pet;
    }
    
    public static PetResponse toDto(Pet entity){
        return new PetResponse(
            entity.getId(),
            entity.getNome(),
            entity.getRaca(),
            entity.getIdade(),
            entity.getPeso(),
            entity.getSexo(),
            entity.getCor(),
            entity.getDonos()
        );
    }
}
