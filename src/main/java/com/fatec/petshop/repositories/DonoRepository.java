package com.fatec.petshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fatec.petshop.entities.Dono;

@Repository
public interface DonoRepository extends JpaRepository<Dono, Long> {

}
