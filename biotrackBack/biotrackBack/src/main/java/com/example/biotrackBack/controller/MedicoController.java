package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.Clinica;
import com.example.biotrackBack.entity.Medico;
import com.example.biotrackBack.entity.MedicoDTO;
import com.example.biotrackBack.service.ClinicaService;
import com.example.biotrackBack.service.MedicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medico")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    public ResponseEntity<Medico> criarMedico(@RequestBody MedicoDTO dto) {
        Medico novo = medicoService.criar(dto);
        return ResponseEntity.ok(novo);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Medico request) {
        return medicoService.loginMedico(request.getCrm(), request.getSenha())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
