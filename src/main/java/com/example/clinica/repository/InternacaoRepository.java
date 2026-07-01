package com.example.clinica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.clinica.model.Internacao;

@Repository
public interface InternacaoRepository extends JpaRepository<Internacao, Long> {
}
