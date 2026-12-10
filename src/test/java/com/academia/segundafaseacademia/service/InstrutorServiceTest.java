package com.academia.segundafaseacademia.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.academia.segundafaseacademia.model.Instrutor;
import com.academia.segundafaseacademia.repository.InstrutorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class InstrutorServiceTest {

    @Mock
    private InstrutorRepository instrutorRepository;

    @InjectMocks
    private InstrutorService instrutorService;

    @Test
    void cadastrarDeveSalvarQuandoCrefNaoExiste() {
        Instrutor instrutor = new Instrutor();
        instrutor.setCref("123456-G/PB");
        when(instrutorRepository.existsByCref("123456-G/PB")).thenReturn(false);
        when(instrutorRepository.save(instrutor)).thenReturn(instrutor);

        assertSame(instrutor, instrutorService.cadastrar(instrutor));
    }

    @Test
    void cadastrarDeveLancarExcecaoQuandoCrefJaExiste() {
        Instrutor instrutor = new Instrutor();
        instrutor.setCref("123456-G/PB");
        when(instrutorRepository.existsByCref("123456-G/PB")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> instrutorService.cadastrar(instrutor));
        verify(instrutorRepository, never()).save(any());
    }
}
