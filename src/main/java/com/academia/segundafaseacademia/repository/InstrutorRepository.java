package com.academia.segundafaseacademia.repository;

import com.academia.segundafaseacademia.model.Instrutor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstrutorRepository extends JpaRepository<Instrutor, Long> {

    boolean existsByCref(String cref);
}
