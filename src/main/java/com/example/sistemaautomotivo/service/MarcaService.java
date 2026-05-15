package com.example.sistemaautomotivo.service;

import com.example.sistemaautomotivo.model.Marca;
import com.example.sistemaautomotivo.repository.MarcaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaService {

    @Autowired
    private MarcaRepository repository;

    public List<Marca> listar() {
        return repository.findAll();
    }

    public Marca salvar(Marca marca) {
        return repository.save(marca);
    }
}