package com.example.sistemaautomotivo.controller;

import com.example.sistemaautomotivo.model.Marca;
import com.example.sistemaautomotivo.service.MarcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marcas")
public class MarcaController {

    @Autowired
    private MarcaService service;

    @GetMapping
    public List<Marca> listar() {
        return service.listar();
    }

    @PostMapping
    public Marca salvar(@RequestBody Marca marca) {
        return service.salvar(marca);
    }
}