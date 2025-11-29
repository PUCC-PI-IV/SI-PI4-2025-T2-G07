package com.example.biotrackBack.service;

import com.example.biotrackBack.entity.Clinica;
import com.example.biotrackBack.repository.ClinicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClinicaService {

    private final ClinicaRepository clinicaRepository;

    public ClinicaService(ClinicaRepository clinicaRepository) {
        this.clinicaRepository = clinicaRepository;
    }

    // Criar nova clínica
    public Clinica salvar(Clinica clinica) {
        return clinicaRepository.save(clinica);
    }

    // Buscar todas
    public List<Clinica> listarTodas() {
        return clinicaRepository.findAll();
    }

    // Buscar por ID
    public Optional<Clinica> buscarPorId(Integer id) {
        return clinicaRepository.findById(id);
    }

    public Optional<Clinica> buscarPorNome(String nome) {
        return clinicaRepository.findByNome(nome);
    }


    // Buscar por token
    public Optional<Clinica> buscarPorToken(String token) {
        return clinicaRepository.findByToken(token);
    }

    public Optional<Clinica> loginClinica(String token) {
        return clinicaRepository.findByToken(token);
    }

    // Atualizar
    public Clinica atualizar(Integer id, Clinica nova) {
        return clinicaRepository.findById(id).map(c -> {
            c.setNome(nova.getNome());
            c.setToken(nova.getToken());
            return clinicaRepository.save(c);
        }).orElseThrow(() -> new RuntimeException("Clínica não encontrada"));
    }

    // Deletar
    public void deletar(Integer id) {
        clinicaRepository.deleteById(id);
    }
}
