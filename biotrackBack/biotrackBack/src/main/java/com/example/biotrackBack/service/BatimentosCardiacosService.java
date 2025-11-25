package com.example.biotrackBack.service;

import com.example.biotrackBack.entity.BatimentosCardiacos;
import com.example.biotrackBack.repository.BatimentosCardiacosRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BatimentosCardiacosService {

    private final BatimentosCardiacosRepository repository;

    public BatimentosCardiacosService(BatimentosCardiacosRepository repository) {
        this.repository = repository;
    }

    public BatimentosCardiacos salvar(BatimentosCardiacos b) {
        return repository.save(b);
    }

    public List<BatimentosCardiacos> listarPorPaciente(Integer pacienteID) {
        return repository.findByPaciente_PacienteID(pacienteID);
    }

}
