package com.example.biotrackBack.service;

import com.example.biotrackBack.dto.AutenticarClinicaDTO;
import com.example.biotrackBack.repository.ClinicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClinicaAutenticar {

    @Autowired
    private ClinicaRepository clinicaRepository;

    @Autowired
    private AutenticacaoService jwtService;

    public String login(AutenticarClinicaDTO dto) {
        var clinica = clinicaRepository.findByToken(dto.getToken())
                .orElseThrow(() -> new RuntimeException("Token inválido"));

        return jwtService.generateToken(
                clinica.getNome(),
                "ROLE_CLINICA"
        );
    }
}