package com.example.sistemaautomotivo.repository;

import com.example.sistemaautomotivo.model.Modelo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModeloRepository extends JpaRepository<Modelo, Long> {
}