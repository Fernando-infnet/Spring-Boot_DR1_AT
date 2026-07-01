package com.example.clinica.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.clinica.dto.MedicoAtendimentoResponse;
import com.example.clinica.model.Consulta;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    @Query("SELECT new com.example.clinica.dto.MedicoAtendimentoResponse(m.nome, m.especialidade, COUNT(c)) " +
           "FROM Medico m LEFT JOIN m.consultas c GROUP BY m ORDER BY COUNT(c) DESC")
    List<MedicoAtendimentoResponse> findMedicosMaisAtendidos();
}
