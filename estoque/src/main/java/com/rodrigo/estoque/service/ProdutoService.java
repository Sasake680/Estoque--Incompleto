package com.rodrigo.estoque.service;

import com.rodrigo.estoque.model.Movimentacao;
import com.rodrigo.estoque.model.Produto;
import com.rodrigo.estoque.model.TipoMovimento;
import com.rodrigo.estoque.repository.MovimentacaoRepository;
import com.rodrigo.estoque.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.time.LocalDate;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    public ProdutoService(ProdutoRepository produtoRepository,
            MovimentacaoRepository movimentacaoRepository) {
        this.produtoRepository = produtoRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Produto salvarProduto(Produto produto) {

        if(produto.getId() == null){
            produto.setDataCadastro(LocalDate.now());
        }

        Produto salvo = produtoRepository.save(produto);

        Movimentacao mov = new Movimentacao();
        mov.setProdutoNome(salvo.getNome());
        mov.setQuantidade(salvo.getQuantidade());
        mov.setData(LocalDate.now());
        mov.setTipo(TipoMovimento.ENTRADA);

        movimentacaoRepository.save(mov);


        return salvo;
    }

    public List<Produto> produtosAcabando() {
        return produtoRepository.findByQuantidadeLessThanEqual(2);
    }

    public List<Produto> produtosVencendo() {
        return produtoRepository.findByDataValidadeBefore(LocalDate.now().plusDays(7));
    }

    public Produto consumirProduto(Long id, Integer quantidade) {

    Produto produto = produtoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

    if (produto.getQuantidade() < quantidade) {
        throw new RuntimeException("Estoque insuficiente");
    }

    produto.setQuantidade(produto.getQuantidade() - quantidade);

    Produto produtoAtualizado = produtoRepository.save(produto);

    Movimentacao movimentacao = new Movimentacao();
    movimentacao.setProdutoNome(produto.getNome());
    movimentacao.setQuantidade(quantidade);
    movimentacao.setData(LocalDate.now());
    movimentacao.setTipo(TipoMovimento.SAIDA);

    movimentacaoRepository.save(movimentacao);

    return produtoAtualizado;
}

    public Produto buscarPorId(Long id){
        return produtoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

    }

    public void deletarProduto(Long id){

        //Produto produto = produtoRepository.findById(id)
        //.orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        // movimentacaoRepository.deleteByProdutoNome(produto.getNome());
        produtoRepository.deleteById(id);

    }

    
}