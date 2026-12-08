package com.academia.segundafaseacademia.service;

import com.academia.segundafaseacademia.model.Plano;
import com.academia.segundafaseacademia.repository.PlanoRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class PlanoService {
    private final PlanoRepository repository;

    public PlanoService(PlanoRepository repository) {
        this.repository = repository;
    }

    public List<Plano> listar() {
        return repository.findAll();
    }

    public Plano salvar(Plano plano) {
        return repository.save(plano);
    }

    public Plano atualizar(Long id, Plano dados) {
        Plano plano = repository.findById(id).orElseThrow(() -> new RuntimeException("Plano não Encontrado"));
        plano.setNome(dados.getNome());
        plano.setValorMensal(dados.getValorMensal());
        plano.setDuracaoMeses(dados.getDuracaoMeses());
        return repository.save(plano);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
