package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.Alerta;
import com.example.biotrackBack.service.AlertaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alertas")
public class AlertaController {

    private final AlertaService service;

    public AlertaController(AlertaService service) {
        this.service = service;
    }

    @PostMapping
    public Alerta enviarAlerta(@RequestBody Alerta alerta) {
        return service.salvar(alerta);
    }

    @GetMapping("/paciente/{id}")
    public List<Alerta> listarPorPaciente(@PathVariable Integer id) {
        return service.listarPorPaciente(id);
    }

    @GetMapping
    public List<Alerta> listarTodos() {
        return service.listarTodos();
    }

}