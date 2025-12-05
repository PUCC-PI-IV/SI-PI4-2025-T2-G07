package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.Alerta;
import com.example.biotrackBack.entity.Pressao;
import com.example.biotrackBack.entity.PressaoDTO;
import com.example.biotrackBack.entity.Paciente;
import com.example.biotrackBack.repository.PacienteRepository;
import com.example.biotrackBack.service.AlertaService;
import com.example.biotrackBack.service.PressaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/pressao")
public class PressaoController {

    private final PressaoService service;
    private final AlertaService alertaService;
    private final PacienteRepository pacienteRepository;

    public PressaoController(
            PressaoService service,
            AlertaService alertaService,
            PacienteRepository pacienteRepository
    ) {
        this.service = service;
        this.alertaService = alertaService;
        this.pacienteRepository = pacienteRepository;
    }

    @PostMapping
    public ResponseEntity<Pressao> criar(@RequestBody PressaoDTO dto) {

        Paciente paciente = pacienteRepository.findById(dto.getPacienteID())
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        Pressao p = new Pressao();
        p.setPaciente(paciente);
        p.setDataHora(dto.getDataHora());
        p.setSistolica(dto.getSistolica());
        p.setDiastolica(dto.getDiastolica());

        Pressao salvo = service.salvar(p);

        LocalDateTime hora = salvo.getDataHora();
        int sis = salvo.getSistolica();
        int dia = salvo.getDiastolica();

        if (sis >= 140 || dia >= 90) {
            Alerta alerta = new Alerta();
            alerta.setTipo("Pressao");
            alerta.setMensagem("Pressão alta detectada: " + sis + "/" + dia + " mmHg");
            alerta.setPaciente(paciente);
            alerta.setData(hora);
            alertaService.salvar(alerta);
        }

        if (sis < 90 || dia < 60) {
            Alerta alerta = new Alerta();
            alerta.setTipo("Pressao");
            alerta.setMensagem("Pressão baixa detectada: " + sis + "/" + dia + " mmHg");
            alerta.setPaciente(paciente);
            alerta.setData(hora);
            alertaService.salvar(alerta);
        }

        return ResponseEntity.ok(salvo);
    }

    @GetMapping("/paciente/{pacienteID}")
    public ResponseEntity<List<Pressao>> listarPorPaciente(@PathVariable Integer pacienteID) {
        return ResponseEntity.ok(service.listarPorPaciente(pacienteID));
    }
}