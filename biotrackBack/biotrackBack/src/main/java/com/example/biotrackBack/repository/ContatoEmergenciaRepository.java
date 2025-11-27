package com.example.biotrackBack.repository;

import com.example.biotrackBack.entity.ContatoEmergencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContatoEmergenciaRepository extends JpaRepository<ContatoEmergencia, Integer> {

    List<ContatoEmergencia> findByPaciente_PacienteID(Integer pacienteID);

}
