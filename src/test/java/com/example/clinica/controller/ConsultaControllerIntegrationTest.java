package com.example.clinica.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;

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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.clinica.model.Medico;
import com.example.clinica.model.Paciente;
import com.example.clinica.repository.MedicoRepository;
import com.example.clinica.repository.PacienteRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ConsultaControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    @BeforeEach
    void setUp() {
        pacienteRepository.deleteAll();
        medicoRepository.deleteAll();
    }

    @Test
    void deveRetornarMedicosMaisAtendidos() throws Exception {
        Paciente paciente = pacienteRepository.save(new Paciente("Fernanda", "22233344455", LocalDate.of(1994, 8, 8), "11911112222"));
        Medico medicoA = medicoRepository.save(new Medico("Dr. Carlos", "CRM-101", "Cardiologia"));
        Medico medicoB = medicoRepository.save(new Medico("Dra. Raquel", "CRM-102", "Ortopedia"));

        String consultaA = objectMapper.writeValueAsString(
                new Object() {
                    public LocalDateTime dataConsulta = LocalDateTime.now().plusDays(1);
                    public String observacoes = "Check-up de rotina";
                    public Long pacienteId = paciente.getId();
                    public Long medicoId = medicoA.getId();
                }
        );

        String consultaB = objectMapper.writeValueAsString(
                new Object() {
                    public LocalDateTime dataConsulta = LocalDateTime.now().plusDays(2);
                    public String observacoes = "Retorno pós-operatório";
                    public Long pacienteId = paciente.getId();
                    public Long medicoId = medicoB.getId();
                }
        );

        mockMvc.perform(post("/consultas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(consultaA))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/consultas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(consultaA))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/consultas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(consultaB))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/consultas/medicos-mais-atendidos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].nome", is("Dr. Carlos")))
                .andExpect(jsonPath("$[0].consultasRealizadas", is(2)))
                .andExpect(jsonPath("$[1].nome", is("Dra. Raquel")))
                .andExpect(jsonPath("$[1].consultasRealizadas", is(1)));
    }
}
