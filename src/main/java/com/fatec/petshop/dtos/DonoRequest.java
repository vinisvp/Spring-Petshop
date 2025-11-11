package com.fatec.petshop.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DonoRequest(
    @NotBlank(message = "Nome é obrigatório!")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres!")
    String nome,
    String telefone,
    @NotBlank(message = "Email é obrigatório!")
    String email
) {

}
