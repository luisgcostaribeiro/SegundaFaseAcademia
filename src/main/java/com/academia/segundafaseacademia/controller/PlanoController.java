package com.academia.segundafaseacademia.controller;

import com.academia.segundafaseacademia.model.Plano;
import com.academia.segundafaseacademia.service.PlanoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/planos")
public class PlanoController {
    private final PlanoService service;

    public PlanoController (PlanoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Plano> listar() {
        return service.listar();
    }

    @PostMapping
    public Plano criar(@RequestBody Plano plano) {
        return service.salvar(plano);
    }

    @PutMapping("/{id}")
    public Plano atualizar(@PathVariable Long id, @RequestBody Plano plano) {
        return service.atualizar(id, plano);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}