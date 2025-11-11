package com.fatec.petshop.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.petshop.dtos.DonoResponse;
import com.fatec.petshop.services.DonoService;

@RestController
@RequestMapping("api/donos")
public class DonoController {
    @Autowired
    private DonoService donoService;

    @GetMapping
    public ResponseEntity<List<DonoResponse>> getDonos(){
        return ResponseEntity.ok(donoService.getDonos());
    }
}
