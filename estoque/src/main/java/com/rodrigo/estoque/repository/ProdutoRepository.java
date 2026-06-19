package com.rodrigo.estoque.repository;

import com.rodrigo.estoque.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.time.LocalDate;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByQuantidadeLessThanEqual(Integer quantidade);

    List<Produto> findByDataValidadeBefore(LocalDate data);

}
