package com.fatec.petshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fatec.petshop.entities.Pet;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {

}
