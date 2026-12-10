package com.academia.segundafaseacademia.controller;

import com.academia.segundafaseacademia.model.Instrutor;
import com.academia.segundafaseacademia.service.InstrutorService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instrutores")
public class InstrutorController {

    private final InstrutorService instrutorService;

    public InstrutorController(InstrutorService instrutorService) {
        this.instrutorService = instrutorService;
    }

    @PostMapping
    public ResponseEntity<Instrutor> criar(@RequestBody Instrutor instrutor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(instrutorService.cadastrar(instrutor));
    }

    @GetMapping
    public List<Instrutor> listar() {
        return instrutorService.listarTodos();
    }

    @GetMapping("/{id}")
    public Instrutor buscar(@PathVariable Long id) {
        return instrutorService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Instrutor atualizar(@PathVariable Long id, @RequestBody Instrutor dados) {
        return instrutorService.atualizar(id, dados);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        instrutorService.remover(id);
        return ResponseEntity.noContent().build();
    }
}
