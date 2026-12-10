package com.academia.segundafaseacademia.controller;

import com.academia.segundafaseacademia.service.FichaTreinoService;
import com.academia.segundafaseacademia.model.FichaTreino;
import org.springframework.web.bind.annotation.*;

import java.util.List;;

@RestController
@RequestMapping("/fichas")
public class FichaTreinoController {
    private final FichaTreinoService service;

    public FichaTreinoController(FichaTreinoService service) {
        this.service = service;
    }

    @GetMapping
    public List<FichaTreino> listar() {
        return service.listar();
    }

    @PostMapping
    public FichaTreino criar(@RequestBody FichaTreino fichaTreino) {
        return service.salvar(fichaTreino);
    }

    @PutMapping("/{id}")
    public FichaTreino atualizar(@PathVariable Long id, @RequestBody FichaTreino fichaTreino) {
        return service.atualizar(id, fichaTreino);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}