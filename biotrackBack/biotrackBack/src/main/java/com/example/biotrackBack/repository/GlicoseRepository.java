package com.example.biotrackBack.repository;

import com.example.biotrackBack.entity.Glicose;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GlicoseRepository extends JpaRepository<Glicose, Integer> {
    List<Glicose> findByPaciente_PacienteID(Integer pacienteID);
}
