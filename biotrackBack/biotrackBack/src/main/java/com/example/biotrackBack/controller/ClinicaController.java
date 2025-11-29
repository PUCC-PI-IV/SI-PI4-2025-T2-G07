package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.Clinica;
import com.example.biotrackBack.service.ClinicaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clinica")
public class ClinicaController {

    private final ClinicaService clinicaService;

    public ClinicaController(ClinicaService clinicaService) {
        this.clinicaService = clinicaService;
    }

    // Criar nova clínica
    @PostMapping
    public ResponseEntity<Clinica> criarClinica(@RequestBody Clinica clinica) {
        Clinica nova = clinicaService.salvar(clinica);
        return ResponseEntity.ok(nova);
    }

    // Buscar todas
    @GetMapping
    public ResponseEntity<List<Clinica>> listarTodas() {
        return ResponseEntity.ok(clinicaService.listarTodas());
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
        return clinicaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/token/{token}")
    public ResponseEntity<?> buscarPorToken(
            @PathVariable String token,
            Authentication authentication) {

        if (authentication == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Autenticação necessária");
        }

        String nomeClinica = authentication.getName();

        return clinicaService.buscarPorToken(token)
                .map(clinica -> {
                    if (!clinica.getNome().equals(nomeClinica)) {
                        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                                .body("Acesso negado");
                    }
                    return ResponseEntity.ok(clinica);
                })
                .orElse(ResponseEntity.notFound().build());
    }


    // Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarClinica(
            @PathVariable Integer id,
            @RequestBody Clinica clinicaAtualizada
    ) {
        try {
            Clinica atualizada = clinicaService.atualizar(id, clinicaAtualizada);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarClinica(@PathVariable Integer id) {
        clinicaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

