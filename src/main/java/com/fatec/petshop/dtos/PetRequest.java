package com.fatec.petshop.dtos;

import java.util.Set;

import jakarta.validation.constraints.NotBlank;

public record PetRequest(
    @NotBlank(message = "Nome é obrigatório!")
    String nome,
    @NotBlank(message = "Espécie é obrigatória!")
    String raca,
    Integer idade,
    Double peso,
    @NotBlank(message = "Sexo é obrigatório!")
    String sexo,
    String cor,
    Set<Long> donoIds
) {

}
