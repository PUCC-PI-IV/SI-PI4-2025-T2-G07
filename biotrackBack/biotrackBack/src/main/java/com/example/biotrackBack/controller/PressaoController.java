package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.Pressao;
import com.example.biotrackBack.service.PressaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pressao")
public class PressaoController {

    private final PressaoService service;

    public PressaoController(PressaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Pressao> criar(@RequestBody Pressao p) {
        Pressao salvo = service.salvar(p);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping("/paciente/{pacienteID}")
    public ResponseEntity<List<Pressao>> listarPorPaciente(@PathVariable Integer pacienteID) {
        return ResponseEntity.ok(service.listarPorPaciente(pacienteID));
    }
}
