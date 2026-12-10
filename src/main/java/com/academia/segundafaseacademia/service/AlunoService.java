package com.academia.segundafaseacademia.service;

import com.academia.segundafaseacademia.model.Aluno;
import com.academia.segundafaseacademia.model.Instrutor;
import com.academia.segundafaseacademia.repository.AlunoRepository;
import com.academia.segundafaseacademia.repository.InstrutorRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final InstrutorRepository instrutorRepository;

    public AlunoService(AlunoRepository alunoRepository, InstrutorRepository instrutorRepository) {
        this.alunoRepository = alunoRepository;
        this.instrutorRepository = instrutorRepository;
    }

    public Aluno cadastrar(Aluno aluno) {
        if (alunoRepository.existsByEmail(aluno.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado: " + aluno.getEmail());
        }
        return alunoRepository.save(aluno);
    }

    @Transactional(readOnly = true)
    public List<Aluno> listarTodos() {
        return alunoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Aluno buscarPorId(Long id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado: " + id));
    }

    public Aluno atualizar(Long id, Aluno dados) {
        Aluno aluno = buscarPorId(id);
        aluno.setNome(dados.getNome());
        aluno.setTelefone(dados.getTelefone());
        aluno.setDataNascimento(dados.getDataNascimento());
        aluno.setPlano(dados.getPlano());
        return aluno;
    }

    public void remover(Long id) {
        alunoRepository.delete(buscarPorId(id));
    }

    public void vincularInstrutor(Long alunoId, Long instrutorId) {
        Aluno aluno = buscarPorId(alunoId);
        Instrutor instrutor = instrutorRepository.findById(instrutorId)
                .orElseThrow(() -> new EntityNotFoundException("Instrutor não encontrado: " + instrutorId));

        // Mantém os dois lados da relação sincronizados
        aluno.getInstrutores().add(instrutor);
        instrutor.getAlunos().add(aluno);
    }
}
