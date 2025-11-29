package com.example.biotrackBack.service;

import com.example.biotrackBack.entity.Clinica;
import com.example.biotrackBack.entity.Medico;
import com.example.biotrackBack.dto.MedicoDTO;
import com.example.biotrackBack.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    @Autowired
    private ClinicaService clinicaService;

    public Medico criar(MedicoDTO dto) {

        Optional<Clinica> clinicaOpt = clinicaService.buscarPorId(dto.getClinicaID());

        if (clinicaOpt.isEmpty()) {
            throw new RuntimeException("Clínica não encontrada!");
        }

        Medico medico = new Medico();
        medico.setClinica(clinicaOpt.get());
        medico.setNome(dto.getNome());
        medico.setCrm(dto.getCrm());
        medico.setCpf(dto.getCpf());
        medico.setEspecialidade(dto.getEspecialidade());
        medico.setDataNascimento(dto.getDataNascimento());
        medico.setEmail(dto.getEmail());
        medico.setGenero(dto.getGenero());
        medico.setSenha(dto.getSenha());

        return medicoRepository.save(medico);
    }

    public Optional<Medico> loginMedico(String crm, String senha) {
        return medicoRepository.findByCrm(crm)
                .filter(m -> m.getSenha().equals(senha));
    }

    public Optional<Medico> buscarPorId(Integer id) {
        return medicoRepository.findById(id);
    }
    public Optional<Medico> buscarPorCrm(String crm) {
        return medicoRepository.findByCrm(crm);
    }
}
