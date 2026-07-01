package com.example.clinica.service;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.clinica.model.Paciente;
import com.example.clinica.repository.PacienteRepository;

import jakarta.persistence.EntityNotFoundException;

@ExtendWith(MockitoExtension.class)
class PacienteServiceTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    @Test
    void deveCadastrarPaciente() {
        Paciente paciente = new Paciente("João", "11122233344", LocalDate.of(1990, 1, 1), "11999999999");
        when(pacienteRepository.save(paciente)).thenReturn(paciente);

        Paciente salvo = pacienteService.cadastrar(paciente);

        assertEquals(paciente, salvo);
        verify(pacienteRepository).save(paciente);
    }

    @Test
    void deveBuscarPacientePorId() {
        Paciente paciente = new Paciente("Maria", "44455566677", LocalDate.of(1988, 2, 2), "11888888888");
        paciente.setId(1L);
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));

        Paciente encontrado = pacienteService.buscarPorId(1L);

        assertEquals(1L, encontrado.getId());
        assertEquals("Maria", encontrado.getNome());
    }

    @Test
    void deveExcluirPaciente() {
        when(pacienteRepository.existsById(1L)).thenReturn(true);

        pacienteService.remover(1L);

        verify(pacienteRepository).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoPacienteNaoExiste() {
        when(pacienteRepository.existsById(99L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> pacienteService.remover(99L));
    }
}
