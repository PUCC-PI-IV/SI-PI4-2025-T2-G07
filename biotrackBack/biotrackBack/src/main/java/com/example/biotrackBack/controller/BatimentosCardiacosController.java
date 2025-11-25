package com.example.biotrackBack.controller;

import com.example.biotrackBack.entity.BatimentosCardiacos;
import com.example.biotrackBack.service.BatimentosCardiacosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/batimentos")
public class BatimentosCardiacosController {

    private final BatimentosCardiacosService service;

    public BatimentosCardiacosController(BatimentosCardiacosService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BatimentosCardiacos> criar(@RequestBody BatimentosCardiacos b) {
        BatimentosCardiacos salvo = service.salvar(b);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping("/paciente/{pacienteID}")
    public ResponseEntity<List<BatimentosCardiacos>> listarPorPaciente(@PathVariable Integer pacienteID) {
        return ResponseEntity.ok(service.listarPorPaciente(pacienteID));
    }

}
