package com.example.biotrackBack.repository;

import com.example.biotrackBack.entity.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertaRepository extends JpaRepository<Alerta, Integer> {

    List<Alerta> findByPaciente_PacienteID(Integer pacienteID);

}
