package com.example.clinica.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.clinica.model.Medico;
import com.example.clinica.repository.MedicoRepository;

@Service
@Transactional
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public Medico cadastrar(Medico medico) {
        return medicoRepository.save(medico);
    }

    @Transactional(readOnly = true)
    public List<Medico> listar() {
        return medicoRepository.findAll();
    }
}
