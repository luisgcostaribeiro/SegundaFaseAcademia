package com.academia.segundafaseacademia.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.academia.segundafaseacademia.model.Aluno;
import com.academia.segundafaseacademia.repository.AlunoRepository;
import com.academia.segundafaseacademia.repository.InstrutorRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AlunoServiceTest {

    @Mock
    private AlunoRepository alunoRepository;

    @Mock
    private InstrutorRepository instrutorRepository;

    @InjectMocks
    private AlunoService alunoService;

    @Test
    void cadastrarDeveSalvarQuandoEmailNaoExiste() {
        Aluno aluno = new Aluno();
        aluno.setEmail("joao@email.com");
        when(alunoRepository.existsByEmail("joao@email.com")).thenReturn(false);
        when(alunoRepository.save(aluno)).thenReturn(aluno);

        Aluno salvo = alunoService.cadastrar(aluno);

        assertSame(aluno, salvo);
        verify(alunoRepository).save(aluno);
    }

    @Test
    void cadastrarDeveLancarExcecaoQuandoEmailJaExiste() {
        Aluno aluno = new Aluno();
        aluno.setEmail("joao@email.com");
        when(alunoRepository.existsByEmail("joao@email.com")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> alunoService.cadastrar(aluno));
        verify(alunoRepository, never()).save(any());
    }

    @Test
    void buscarPorIdDeveLancarExcecaoQuandoNaoExiste() {
        when(alunoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> alunoService.buscarPorId(99L));
    }
}
