package com.fatec.petshop.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

import com.fatec.petshop.dtos.PetRequest;
import com.fatec.petshop.dtos.PetResponse;
import com.fatec.petshop.services.PetService;

@RestController
@RequestMapping("api/pets")
public class PetController {
    @Autowired
    private PetService petService;

    @PostMapping
    public ResponseEntity<PetResponse> savePet(@Valid @RequestBody PetRequest request){
        PetResponse response = petService.savePet(request);

        URI uri = ServletUriComponentsBuilder
                  .fromCurrentRequest() //localhost:8080/api/pets
                  .path("/{id}") //localhost:8080/api/pets/{id}
                  .buildAndExpand(response.id()) //localhost:8080/api/pets/2
                  .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @GetMapping
    public ResponseEntity<List<PetResponse>> getPets(){
        return ResponseEntity.ok(petService.getPets());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable long id){
        petService.deletePet(id);
        return ResponseEntity.noContent().build();
    }
}
