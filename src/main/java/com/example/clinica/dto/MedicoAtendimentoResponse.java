package com.example.clinica.dto;

public class MedicoAtendimentoResponse {

    private String nome;
    private String especialidade;
    private long consultasRealizadas;

    public MedicoAtendimentoResponse(String nome, String especialidade, long consultasRealizadas) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.consultasRealizadas = consultasRealizadas;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public long getConsultasRealizadas() {
        return consultasRealizadas;
    }
}
