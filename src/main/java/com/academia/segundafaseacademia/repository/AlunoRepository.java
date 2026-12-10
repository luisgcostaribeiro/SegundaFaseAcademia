package com.academia.segundafaseacademia.repository;

import com.academia.segundafaseacademia.model.Aluno;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    boolean existsByEmail(String email);

    List<Aluno> findByPlanoId(Long planoId);
}
