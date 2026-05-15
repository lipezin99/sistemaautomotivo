package com.example.sistemaautomotivo.controller;

import com.example.sistemaautomotivo.model.Modelo;
import com.example.sistemaautomotivo.service.ModeloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modelos")
public class ModeloController {

    @Autowired
    private ModeloService service;

    @GetMapping
    public List<Modelo> listar() {
        return service.listar();
    }

    @PostMapping
    public Modelo salvar(@RequestBody Modelo modelo) {
        return service.salvar(modelo);
    }
}