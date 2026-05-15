package com.example.sistemaautomotivo.service;

import com.example.sistemaautomotivo.model.Modelo;
import com.example.sistemaautomotivo.repository.ModeloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModeloService {

    @Autowired
    private ModeloRepository repository;

    public List<Modelo> listar() {
        return repository.findAll();
    }

    public Modelo salvar(Modelo modelo) {
        return repository.save(modelo);
    }
}