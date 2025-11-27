package com.example.biotrackBack.service;

import com.example.biotrackBack.entity.ContatoEmergencia;
import com.example.biotrackBack.repository.ContatoEmergenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContatoEmergenciaService {

    private final ContatoEmergenciaRepository repository;

    public ContatoEmergenciaService(ContatoEmergenciaRepository repository) {
        this.repository = repository;
    }

    public ContatoEmergencia salvar(ContatoEmergencia contato) {
        return repository.save(contato);
    }
    

    public List<ContatoEmergencia> listarPorPaciente(Integer pacienteID) {
        return repository.findByPaciente_PacienteID(pacienteID);
    }

    public List<ContatoEmergencia> listarTodos() {
        return repository.findAll();
    }
}
