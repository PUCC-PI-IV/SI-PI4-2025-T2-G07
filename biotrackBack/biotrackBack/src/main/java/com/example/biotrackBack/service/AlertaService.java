package com.example.biotrackBack.service;

import com.example.biotrackBack.entity.Alerta;
import com.example.biotrackBack.repository.AlertaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertaService {

    private final AlertaRepository repository;

    public AlertaService(AlertaRepository repository) {
        this.repository = repository;
    }

    public Alerta salvar(Alerta alerta) {
        return repository.save(alerta);
    }

    public List<Alerta> listarPorPaciente(Integer pacienteID) {
        return repository.findByPaciente_PacienteID(pacienteID);
    }

    public List<Alerta> listarTodos() {
        return repository.findAll();
    }
}
