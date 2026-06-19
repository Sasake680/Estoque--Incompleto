package com.rodrigo.estoque.repository;

import com.rodrigo.estoque.model.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    // void deleteByProdutoNome(String nome);

}