package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.Glicose;
import com.example.biotrackBack.service.GlicoseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/glicose")
public class GlicoseController {

    private final GlicoseService service;

    public GlicoseController(GlicoseService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Glicose> criar(@RequestBody Glicose g) {
        Glicose salvo = service.salvar(g);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping("/paciente/{pacienteID}")
    public ResponseEntity<List<Glicose>> listarPorPaciente(@PathVariable Integer pacienteID) {
        return ResponseEntity.ok(service.listarPorPaciente(pacienteID));
    }

}
