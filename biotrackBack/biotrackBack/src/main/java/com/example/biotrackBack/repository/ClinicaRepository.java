package com.example.biotrackBack.repository;

import com.example.biotrackBack.entity.Clinica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClinicaRepository extends JpaRepository<Clinica, Integer> {

    Optional<Clinica> findByToken(String token);
    Optional<Clinica> findByNome(String nome);

}
