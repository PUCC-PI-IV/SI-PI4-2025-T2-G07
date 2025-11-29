package com.example.biotrackBack.controller;

import com.example.biotrackBack.dto.AutenticarClinicaDTO;
import com.example.biotrackBack.dto.AutenticarMedicoDTO;
import com.example.biotrackBack.service.ClinicaAutenticar;
import com.example.biotrackBack.service.MedicoAutenticar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AutenticarController {

    @Autowired
    private MedicoAutenticar authMedico;

    @Autowired
    private ClinicaAutenticar authClinica;

    @PostMapping("/loginMedico")
    public ResponseEntity<?> loginMedico(@RequestBody AutenticarMedicoDTO dto) {
        String token = authMedico.login(dto);
        return ResponseEntity.ok(new TokenResponse(token));
    }

    @PostMapping("/loginClinica")
    public ResponseEntity<?> loginClinica(@RequestBody AutenticarClinicaDTO dto) {
        String token = authClinica.login(dto);
        return ResponseEntity.ok(new TokenResponse(token));
    }

    record TokenResponse(String token){}
}
