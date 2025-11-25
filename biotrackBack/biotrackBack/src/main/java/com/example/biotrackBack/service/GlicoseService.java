package com.example.biotrackBack.service;

import com.example.biotrackBack.entity.Glicose;
import com.example.biotrackBack.repository.GlicoseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GlicoseService {

    private final GlicoseRepository glicoseRepository;

    public GlicoseService(GlicoseRepository glicoseRepository) {
        this.glicoseRepository = glicoseRepository;
    }

    public Glicose salvar(Glicose g) {
        return glicoseRepository.save(g);
    }

    public List<Glicose> listarPorPaciente(Integer pacienteID) {
        return glicoseRepository.findByPaciente_PacienteID(pacienteID);
    }
}
