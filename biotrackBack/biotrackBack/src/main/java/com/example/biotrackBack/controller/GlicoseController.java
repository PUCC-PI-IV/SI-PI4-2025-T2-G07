package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.Alerta;
import com.example.biotrackBack.entity.Glicose;
import com.example.biotrackBack.entity.GlicoseDTO;
import com.example.biotrackBack.entity.Paciente;
import com.example.biotrackBack.repository.PacienteRepository;
import com.example.biotrackBack.service.AlertaService;
import com.example.biotrackBack.service.GlicoseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/glicose")
public class GlicoseController {

    private final GlicoseService service;
    private final AlertaService alertaService;
    private final PacienteRepository pacienteRepository;

    public GlicoseController(
            GlicoseService service,
            AlertaService alertaService,
            PacienteRepository pacienteRepository
    ) {
        this.service = service;
        this.alertaService = alertaService;
        this.pacienteRepository = pacienteRepository;
    }

    @PostMapping
    public ResponseEntity<Glicose> criar(@RequestBody GlicoseDTO dto) {

        Paciente paciente = pacienteRepository.findById(dto.getPacienteID())
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        Glicose g = new Glicose();
        g.setPaciente(paciente);
        g.setDataHora(dto.getDataHora());
        g.setValor(dto.getValor());

        Glicose salvo = service.salvar(g);

        Double gValor = Double.valueOf(salvo.getValor());
        LocalDateTime hora = salvo.getDataHora();

        if (gValor >= 99) {
            Alerta alerta = new Alerta();
            alerta.setTipo("Glicose");
            alerta.setMensagem("Valor de glicose alto: " + gValor + " mg/dL");
            alerta.setPaciente(paciente);
            alerta.setData(hora);
            alertaService.salvar(alerta);
        }

        if (gValor <= 70) {
            Alerta alerta = new Alerta();
            alerta.setTipo("Glicose");
            alerta.setMensagem("Valor de glicose baixo: " + gValor + " mg/dL");
            alerta.setPaciente(paciente);
            alerta.setData(hora);
            alertaService.salvar(alerta);
        }

        return ResponseEntity.ok(salvo);
    }

    @GetMapping("/paciente/{pacienteID}")
    public ResponseEntity<List<Glicose>> listarPorPaciente(@PathVariable Integer pacienteID) {
        return ResponseEntity.ok(service.listarPorPaciente(pacienteID));
    }
}