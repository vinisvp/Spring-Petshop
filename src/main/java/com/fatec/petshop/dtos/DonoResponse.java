package com.fatec.petshop.dtos;

import java.util.Set;
import com.fatec.petshop.entities.Pet;

public record DonoResponse(
    Long id,
    String nome,
    String telefone,
    String email,
    Set<Pet> pets
) {
}
