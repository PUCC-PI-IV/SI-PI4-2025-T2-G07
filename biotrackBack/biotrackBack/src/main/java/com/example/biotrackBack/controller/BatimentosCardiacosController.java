package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.Alerta;
import com.example.biotrackBack.entity.BatimentosCardiacos;
import com.example.biotrackBack.entity.BatimentosCardiacosDTO;
import com.example.biotrackBack.entity.Paciente;
import com.example.biotrackBack.repository.PacienteRepository;
import com.example.biotrackBack.service.AlertaService;
import com.example.biotrackBack.service.BatimentosCardiacosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/batimentos")
public class BatimentosCardiacosController {

    private final BatimentosCardiacosService service;
    private final AlertaService alertaService;
    private final PacienteRepository pacienteRepository;

    public BatimentosCardiacosController(
            BatimentosCardiacosService service,
            AlertaService alertaService,
            PacienteRepository pacienteRepository
    ) {
        this.service = service;
        this.alertaService = alertaService;
        this.pacienteRepository = pacienteRepository;
    }

    @PostMapping
    public ResponseEntity<BatimentosCardiacos> criar(@RequestBody BatimentosCardiacosDTO dto) {

        Paciente paciente = pacienteRepository.findById(dto.getPacienteID())
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        BatimentosCardiacos b = new BatimentosCardiacos();
        b.setPaciente(paciente);
        b.setDataHora(dto.getDataHora());
        b.setValor(dto.getValor());

        BatimentosCardiacos salvo = service.salvar(b);

        Double freq = Double.valueOf(b.getValor());

        LocalDateTime hora = salvo.getDataHora();

        if (freq > 100) {
            Alerta alerta = new Alerta();
            alerta.setTipo("Batimentos");
            alerta.setMensagem("Frequência cardíaca alta: " + freq + " bpm");
            alerta.setPaciente(paciente);
            alerta.setData(hora);
            alertaService.salvar(alerta);
        }

        if (freq < 60) {
            Alerta alerta = new Alerta();
            alerta.setTipo("Batimentos");
            alerta.setMensagem("Frequência cardíaca baixa: " + freq + " bpm");
            alerta.setPaciente(paciente);
            alerta.setData(hora);
            alertaService.salvar(alerta);
        }

        return ResponseEntity.ok(salvo);
    }

    @GetMapping("/paciente/{pacienteID}")
    public ResponseEntity<List<BatimentosCardiacos>> listarPorPaciente(@PathVariable Integer pacienteID) {
        return ResponseEntity.ok(service.listarPorPaciente(pacienteID));
    }

}
