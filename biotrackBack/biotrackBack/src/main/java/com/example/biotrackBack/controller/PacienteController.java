package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.BuscarPacienteDTO;
import com.example.biotrackBack.entity.Paciente;
import com.example.biotrackBack.entity.Medico;
import com.example.biotrackBack.entity.PacienteDTO;
import com.example.biotrackBack.service.PacienteService;
import com.example.biotrackBack.service.MedicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/paciente")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping
    public ResponseEntity<Paciente> criarPaciente(@RequestBody PacienteDTO dto) {
        Paciente novo = pacienteService.criar(dto);
        return ResponseEntity.ok(novo);
    }

    @PostMapping("/buscar")
    public List<Paciente> buscar(@RequestBody BuscarPacienteDTO filtro) {
        return pacienteService.buscar(filtro.getNome(), filtro.getMedicoID());
    }




}
