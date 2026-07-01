package com.example.clinica.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.clinica.model.Medico;
import com.example.clinica.repository.MedicoRepository;

@ExtendWith(MockitoExtension.class)
class MedicoServiceTest {

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    void deveCadastrarMedico() {
        Medico medico = new Medico("Dr. José", "CRM-777", "Cardiologia");
        when(medicoRepository.save(medico)).thenReturn(medico);

        Medico salvo = medicoService.cadastrar(medico);

        assertEquals(medico, salvo);
        verify(medicoRepository).save(medico);
    }
}
