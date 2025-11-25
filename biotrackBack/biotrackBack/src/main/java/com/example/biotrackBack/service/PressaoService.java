package com.example.biotrackBack.service;

import com.example.biotrackBack.entity.Pressao;
import com.example.biotrackBack.repository.PressaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PressaoService {

    private final PressaoRepository repository;

    public PressaoService(PressaoRepository repository) {
        this.repository = repository;
    }

    public Pressao salvar(Pressao p) {
        return repository.save(p);
    }

    public List<Pressao> listarPorPaciente(Integer pacienteID) {
        return repository.findByPaciente_PacienteID(pacienteID);
    }

}
