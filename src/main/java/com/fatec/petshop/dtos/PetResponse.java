package com.fatec.petshop.dtos;

import java.util.Set;
import com.fatec.petshop.entities.Dono;

public record PetResponse(
    Long id,
    String nome,
    String raca,
    Integer idade,
    Double peso,
    String sexo,
    String cor,
    Set<Dono> donos
) {

}
