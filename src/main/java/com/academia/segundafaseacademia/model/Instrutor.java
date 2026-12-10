package com.academia.segundafaseacademia.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "instrutor")
@Getter
@Setter
@NoArgsConstructor
public class Instrutor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String especialidade;

    @Column(nullable = false, unique = true)
    private String cref;

    @ManyToMany(mappedBy = "instrutores")
    @JsonIgnore
    private Set<Aluno> alunos = new HashSet<>();
}
