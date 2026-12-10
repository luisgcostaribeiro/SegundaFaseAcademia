package com.academia.segundafaseacademia.service;

import com.academia.segundafaseacademia.model.Instrutor;
import com.academia.segundafaseacademia.repository.InstrutorRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InstrutorService {

    private final InstrutorRepository instrutorRepository;

    public InstrutorService(InstrutorRepository instrutorRepository) {
        this.instrutorRepository = instrutorRepository;
    }

    public Instrutor cadastrar(Instrutor instrutor) {
        if (instrutorRepository.existsByCref(instrutor.getCref())) {
            throw new IllegalArgumentException("CREF já cadastrado: " + instrutor.getCref());
        }
        return instrutorRepository.save(instrutor);
    }

    @Transactional(readOnly = true)
    public List<Instrutor> listarTodos() {
        return instrutorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Instrutor buscarPorId(Long id) {
        return instrutorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Instrutor não encontrado: " + id));
    }

    public Instrutor atualizar(Long id, Instrutor dados) {
        Instrutor instrutor = buscarPorId(id);
        instrutor.setNome(dados.getNome());
        instrutor.setEspecialidade(dados.getEspecialidade());
        return instrutor;
    }

    public void remover(Long id) {
        Instrutor instrutor = buscarPorId(id);
        // Remove o vínculo com os alunos antes de excluir
        instrutor.getAlunos().forEach(aluno -> aluno.getInstrutores().remove(instrutor));
        instrutorRepository.delete(instrutor);
    }
}
