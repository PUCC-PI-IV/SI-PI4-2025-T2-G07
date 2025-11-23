package com.example.biotrackBack.repository;

import com.example.biotrackBack.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Integer> {

    List<Paciente> findByNomeContainingIgnoreCaseAndMedicoMedicoID(String nome, Integer id);

}
