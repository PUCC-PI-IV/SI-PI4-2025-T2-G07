package com.example.biotrackBack.service;

import com.example.biotrackBack.dto.AutenticarMedicoDTO;
import com.example.biotrackBack.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MedicoAutenticar {

    @Autowired
    private MedicoRepository medicoRepository;

    @Autowired
    private AutenticacaoService jwtService;

    public String login(AutenticarMedicoDTO dto) {
        var medico = medicoRepository.findByCrm(dto.getCrm())
                .filter(m -> m.getSenha().equals(dto.getSenha()))
                .orElseThrow(() -> new RuntimeException("CRM ou senha inválidos"));

        return jwtService.generateToken(
                medico.getCrm(),
                "ROLE_MEDICO"
        );
    }
}