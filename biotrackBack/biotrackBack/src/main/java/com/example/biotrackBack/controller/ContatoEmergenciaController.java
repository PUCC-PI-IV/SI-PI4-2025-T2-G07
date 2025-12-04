package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.ContatoEmergencia;
import com.example.biotrackBack.service.ContatoEmergenciaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contatos-emergencia")
public class ContatoEmergenciaController {

    private final ContatoEmergenciaService service;

    public ContatoEmergenciaController(ContatoEmergenciaService service) {
        this.service = service;
    }

    @PostMapping
    public ContatoEmergencia salvar(@RequestBody ContatoEmergencia contato) {
        return service.salvar(contato);
    }

    @GetMapping("/paciente/{pacienteID}")
    public List<ContatoEmergencia> listarPorPaciente(@PathVariable Integer pacienteID) {
        return service.listarPorPaciente(pacienteID);
    }

    @GetMapping
    public List<ContatoEmergencia> listarTodos() {
        return service.listarTodos();
    }
}