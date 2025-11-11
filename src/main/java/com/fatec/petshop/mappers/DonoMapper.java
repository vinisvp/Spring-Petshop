package com.fatec.petshop.mappers;

import com.fatec.petshop.dtos.DonoRequest;
import com.fatec.petshop.dtos.DonoResponse;
import com.fatec.petshop.entities.Dono;
import java.util.stream.Collectors;

public class DonoMapper {
    public static Dono toEntity(DonoRequest request){
        Dono dono = new Dono();

        dono.setNome(request.nome());
        dono.setTelefone(request.telefone());
        dono.setEmail(request.email());

        return dono;
    }

    public static DonoResponse toDto(Dono entity){
        return new DonoResponse(
            entity.getId(),
            entity.getNome(),
            entity.getTelefone(),
            entity.getEmail(),
            entity.getPets()
        );
    }
}
