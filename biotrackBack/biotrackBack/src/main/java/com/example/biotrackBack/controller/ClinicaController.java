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

        String normalized = token == null ? "" : token.trim();
        if (normalized.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Token da clínica ausente ou inválido.");
        }

        return clinicaService.buscarPorToken(normalized)
                .map(clinica -> {
                  
                    if (authentication != null) {
                        String nomeClinica = authentication.getName();
                        if (nomeClinica != null && !clinica.getNome().equals(nomeClinica)) {
                            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                                    .body("Acesso negado");
                        }
                    }
                    return ResponseEntity.ok(clinica);
                })
                
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Token inválido"));
    }

    // Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarClinica(
            @PathVariable Integer id,
            @RequestBody Clinica clinicaAtualizada) {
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
