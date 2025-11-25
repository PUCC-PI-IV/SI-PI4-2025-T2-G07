package com.example.biotrackBack.repository;

import com.example.biotrackBack.entity.Pressao;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PressaoRepository extends JpaRepository<Pressao, Integer> {
    List<Pressao> findByPaciente_PacienteID(Integer pacienteID);
}
