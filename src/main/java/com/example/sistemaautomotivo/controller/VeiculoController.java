package com.example.sistemaautomotivo.controller;

import com.example.sistemaautomotivo.model.Veiculo;
import com.example.sistemaautomotivo.service.VeiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    @Autowired
    private VeiculoService service;

    @GetMapping
    public List<Veiculo> listar() {
        return service.listar();
    }

    @PostMapping
    public Veiculo salvar(@RequestBody Veiculo veiculo) {
        return service.salvar(veiculo);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id,
                             @RequestBody Veiculo veiculo) {

        return service.atualizar(id, veiculo);
    }

    @GetMapping("/marca/{marca}")
    public List<Veiculo> buscarPorMarca(@PathVariable String marca) {
        return service.buscarPorMarca(marca);
    }

    @GetMapping("/modelo/{modelo}")
    public List<Veiculo> buscarPorModelo(@PathVariable String modelo) {
        return service.buscarPorModelo(modelo);
    }

    @GetMapping("/ano/{ano}")
    public List<Veiculo> buscarPorAno(@PathVariable int ano) {
        return service.buscarPorAno(ano);
    }

    @GetMapping("/status/{status}")
    public List<Veiculo> buscarPorStatus(@PathVariable String status) {
        return service.buscarPorStatus(status);
    }

    @GetMapping("/preco/{preco}")
    public List<Veiculo> buscarPorPreco(@PathVariable double preco) {
        return service.buscarPorPreco(preco);
    }
}