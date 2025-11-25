package com.example.biotrackBack.repository;

import com.example.biotrackBack.entity.BatimentosCardiacos;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BatimentosCardiacosRepository extends JpaRepository<BatimentosCardiacos, Integer> {
    List<BatimentosCardiacos> findByPaciente_PacienteID(Integer pacienteID);
}
