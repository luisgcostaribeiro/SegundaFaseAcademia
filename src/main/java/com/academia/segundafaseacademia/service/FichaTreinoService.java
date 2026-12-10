package com.academia.segundafaseacademia.service;

import com.academia.segundafaseacademia.model.FichaTreino;
import com.academia.segundafaseacademia.repository.FichaTreinoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FichaTreinoService {
    private final FichaTreinoRepository repository;

    public FichaTreinoService(FichaTreinoRepository repository) {
        this.repository = repository;
    }

    public List<FichaTreino> listar() {
        return repository.findAll();
    }

    public FichaTreino salvar(FichaTreino fichaTreino) {
        return repository.save(fichaTreino);
    }

    public FichaTreino atualizar(Long id, FichaTreino dados) {
        FichaTreino fichaTreino = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ficha não encontrada"));
        fichaTreino.setObjetivo(dados.getObjetivo());
        fichaTreino.setDescricaoExercicios(dados.getDescricaoExercicios());
        fichaTreino.setDataCriacao(dados.getDataCriacao());
        return repository.save(fichaTreino);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}