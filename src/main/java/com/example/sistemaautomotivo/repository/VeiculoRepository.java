package com.example.sistemaautomotivo.repository;

import com.example.sistemaautomotivo.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByAno(int ano);

    List<Veiculo> findByStatus(String status);

    List<Veiculo> findByPrecoLessThanEqual(double preco);

    List<Veiculo> findByModeloNome(String modelo);

    List<Veiculo> findByModeloMarcaNome(String marca);
}