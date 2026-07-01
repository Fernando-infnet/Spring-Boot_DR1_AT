package com.example.clinica.controller;

import java.time.LocalDate;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.clinica.model.Paciente;
import com.example.clinica.repository.PacienteRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PacienteControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PacienteRepository pacienteRepository;

    @BeforeEach
    void setUp() {
        pacienteRepository.deleteAll();
    }

    @Test
    void deveCadastrarPacienteViaApi() throws Exception {
        String payload = "{\"nome\":\"Ana\",\"cpf\":\"12345678909\",\"dataNascimento\":\"1995-01-01\",\"telefone\":\"11999999999\"}";

        mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome", is("Ana")))
                .andExpect(jsonPath("$.cpf", is("12345678909")))
                .andExpect(jsonPath("$.telefone", is("11999999999")));

        assertPacientePersistido("12345678909");
    }

    @Test
    void deveBuscarPacienteCadastrado() throws Exception {
        Paciente paciente = pacienteRepository.save(new Paciente("Bruno", "98765432100", LocalDate.of(2000, 2, 2), "11888888888"));

        mockMvc.perform(get("/pacientes/{id}", paciente.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(paciente.getId().intValue())))
                .andExpect(jsonPath("$.nome", is("Bruno")));
    }

    @Test
    void deveListarTodosOsPacientes() throws Exception {
        pacienteRepository.save(new Paciente("Carlos", "55544433322", LocalDate.of(1991, 3, 3), "11777777777"));
        pacienteRepository.save(new Paciente("Diana", "66655544433", LocalDate.of(1992, 4, 4), "11666666666"));

        mockMvc.perform(get("/pacientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void deveExcluirPaciente() throws Exception {
        Paciente paciente = pacienteRepository.save(new Paciente("Eduardo", "11122233344", LocalDate.of(1993, 5, 5), "11555555555"));

        mockMvc.perform(delete("/pacientes/{id}", paciente.getId()))
                .andExpect(status().isNoContent());

        assertPacienteNaoExiste(paciente.getId());
    }

    private void assertPacientePersistido(String cpf) {
        assert pacienteRepository.findByCpf(cpf).isPresent();
    }

    private void assertPacienteNaoExiste(Long id) {
        assert pacienteRepository.findById(id).isEmpty();
    }
}
