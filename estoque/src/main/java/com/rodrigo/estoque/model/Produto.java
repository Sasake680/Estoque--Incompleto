package com.rodrigo.estoque.model;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String nome;

    private Integer quantidade;

    private Integer quantidadeMinima;

    private LocalDate dataValidade;

    private LocalDate dataCadastro;

    

    
}
