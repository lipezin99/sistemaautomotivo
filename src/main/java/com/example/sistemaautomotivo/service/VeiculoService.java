package com.example.sistemaautomotivo.service;

import com.example.sistemaautomotivo.model.Veiculo;
import com.example.sistemaautomotivo.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {

    @Autowired
    private VeiculoRepository repository;

    public List<Veiculo> listar() {
        return repository.findAll();
    }

    public Veiculo salvar(Veiculo veiculo) {
        return repository.save(veiculo);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public Veiculo atualizar(Long id, Veiculo novoVeiculo) {

        Veiculo veiculo = repository.findById(id).orElseThrow();

        veiculo.setAno(novoVeiculo.getAno());
        veiculo.setCor(novoVeiculo.getCor());
        veiculo.setPreco(novoVeiculo.getPreco());
        veiculo.setQuilometragem(novoVeiculo.getQuilometragem());
        veiculo.setStatus(novoVeiculo.getStatus());
        veiculo.setModelo(novoVeiculo.getModelo());

        return repository.save(veiculo);
    }

    public List<Veiculo> buscarPorMarca(String marca) {
        return repository.findByModeloMarcaNome(marca);
    }

    public List<Veiculo> buscarPorModelo(String modelo) {
        return repository.findByModeloNome(modelo);
    }

    public List<Veiculo> buscarPorAno(int ano) {
        return repository.findByAno(ano);
    }

    public List<Veiculo> buscarPorStatus(String status) {
        return repository.findByStatus(status);
    }

    public List<Veiculo> buscarPorPreco(double preco) {
        return repository.findByPrecoLessThanEqual(preco);
    }
}