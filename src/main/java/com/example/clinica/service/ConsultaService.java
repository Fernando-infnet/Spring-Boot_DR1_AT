package com.example.clinica.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.clinica.dto.ConsultaRequest;
import com.example.clinica.dto.MedicoAtendimentoResponse;
import com.example.clinica.model.Consulta;
import com.example.clinica.model.Medico;
import com.example.clinica.model.Paciente;
import com.example.clinica.repository.ConsultaRepository;
import com.example.clinica.repository.MedicoRepository;
import com.example.clinica.repository.PacienteRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaService(ConsultaRepository consultaRepository,
                           PacienteRepository pacienteRepository,
                           MedicoRepository medicoRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    public Consulta cadastrar(ConsultaRequest request) {
        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado"));
        Medico medico = medicoRepository.findById(request.getMedicoId())
                .orElseThrow(() -> new EntityNotFoundException("Médico não encontrado"));

        Consulta consulta = new Consulta();
        consulta.setDataConsulta(request.getDataConsulta());
        consulta.setObservacoes(request.getObservacoes());
        consulta.setPaciente(paciente);
        consulta.setMedico(medico);

        paciente.getConsultas().add(consulta);
        medico.getConsultas().add(consulta);
        return consultaRepository.save(consulta);
    }

    @Transactional(readOnly = true)
    public List<MedicoAtendimentoResponse> listarMedicosMaisAtendidos() {
        return consultaRepository.findMedicosMaisAtendidos();
    }
}
