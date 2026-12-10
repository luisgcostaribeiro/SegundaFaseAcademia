package com.academia.segundafaseacademia.controller;

import com.academia.segundafaseacademia.model.Aluno;
import com.academia.segundafaseacademia.service.AlunoService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    public ResponseEntity<Aluno> criar(@RequestBody Aluno aluno) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alunoService.cadastrar(aluno));
    }

    @GetMapping
    public List<Aluno> listar() {
        return alunoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Aluno buscar(@PathVariable Long id) {
        return alunoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Aluno atualizar(@PathVariable Long id, @RequestBody Aluno dados) {
        return alunoService.atualizar(id, dados);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        alunoService.remover(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{alunoId}/instrutores/{instrutorId}")
    public ResponseEntity<Void> vincularInstrutor(@PathVariable Long alunoId, @PathVariable Long instrutorId) {
        alunoService.vincularInstrutor(alunoId, instrutorId);
        return ResponseEntity.noContent().build();
    }
}
