package com.example.biotrackBack.repository;

import com.example.biotrackBack.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MedicoRepository extends JpaRepository<Medico, Integer> {

    Optional<Medico> findByCrm(String crm);
}
