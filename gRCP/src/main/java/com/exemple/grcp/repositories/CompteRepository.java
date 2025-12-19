package com.exemple.grcp.repositories;


import com.exemple.grcp.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, String> {
}