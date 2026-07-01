package com.example.clinica.config;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.clinica.model.Medico;
import com.example.clinica.model.Paciente;
import com.example.clinica.repository.MedicoRepository;
import com.example.clinica.repository.PacienteRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    public DataLoader(MedicoRepository medicoRepository, PacienteRepository pacienteRepository) {
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @Override
    public void run(String... args) {
        if (medicoRepository.count() == 0) {
            medicoRepository.save(new Medico("Cardiologista", "CRM-001", "Cardiologia"));
            medicoRepository.save(new Medico("Ortopedista", "CRM-002", "Ortopedia"));
        }

        if (pacienteRepository.count() == 0) {
            pacienteRepository.save(new Paciente("João Silva", "12345678900", LocalDate.of(1990, 1, 10), "11999990000"));
            pacienteRepository.save(new Paciente("Maria Oliveira", "98765432100", LocalDate.of(1985, 5, 20), "11988887777"));
        }
    }
}
