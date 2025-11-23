package com.example.biotrackBack.service;

import com.example.biotrackBack.entity.Medico;
import com.example.biotrackBack.entity.Paciente;
import com.example.biotrackBack.entity.PacienteDTO;
import com.example.biotrackBack.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private MedicoService medicoService;

    public Paciente criar(PacienteDTO dto) {

        Optional<Medico> medico = medicoService.buscarPorId(dto.getMedicoID());

        if (medico.isEmpty()) {
            throw new RuntimeException("Médico não encontrad0!");
        }

        Paciente paciente = new Paciente();
        paciente.setMedico(medico.get());
        paciente.setNome(dto.getNome());
        paciente.setCpf(dto.getCpf());
        paciente.setTelefone(dto.getTelefone());
        paciente.setEmail(dto.getEmail());
        paciente.setGenero(dto.getGenero());
        paciente.setEstadoCivil(dto.getEstadoCivil());
        paciente.setEndereco(dto.getEndereco());
        paciente.setPlanoDeSaude(dto.getPlanoDeSaude());
        paciente.setNacionalidade(dto.getNacionalidade());
        paciente.setDataNascimento(dto.getDataNascimento());

        return pacienteRepository.save(paciente);
    }

    public List<Paciente> buscar(String nome, Integer id) {
        return pacienteRepository.findByNomeContainingIgnoreCaseAndMedicoMedicoID(nome, id);
    }

}
