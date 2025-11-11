package com.fatec.petshop.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.petshop.dtos.DonoResponse;
import com.fatec.petshop.mappers.DonoMapper;
import com.fatec.petshop.repositories.DonoRepository;

@Service
public class DonoService {
    @Autowired
    private DonoRepository donoRepository;

    public List<DonoResponse> getDonos(){
        return donoRepository.findAll()
                             .stream()
                             .map(DonoMapper::toDto)
                             .toList();
    }
}
