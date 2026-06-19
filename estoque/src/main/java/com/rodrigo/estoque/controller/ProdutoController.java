package com.rodrigo.estoque.controller;

import com.rodrigo.estoque.model.Produto;
import com.rodrigo.estoque.repository.ProdutoRepository;
import com.rodrigo.estoque.service.ProdutoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
    this.produtoService = produtoService;
    }

    @GetMapping
    public List <Produto> listarProdutos(){
        return produtoService.listarProdutos();
    }

    @PostMapping
    public Produto salvarProduto(@RequestBody Produto produto){
        return produtoService.salvarProduto(produto);
    }

    @GetMapping("/vencendo")
    public List<Produto> produtosVencendo(){
        return produtoService.produtosVencendo();
    }

    @PutMapping("/consumir/{id}") 
    public Produto consumirProduto(@PathVariable Long id, @RequestParam Integer quantidade) {
    return produtoService.consumirProduto(id, quantidade);
    }

    @GetMapping("/acabando")
    public List<Produto> ProdutosAcabando(){
        return produtoService.produtosAcabando();
    }

    @PutMapping("/{id}")
    public Produto atualizarProduto(@PathVariable Long id, @RequestBody Produto produto) {

        Produto produtoExistente = produtoService.buscarPorId(id);

        produtoExistente.setNome(produto.getNome());
        produtoExistente.setQuantidade(produto.getQuantidade());
        produtoExistente.setDataValidade(produto.getDataValidade());

        return produtoService.salvarProduto(produtoExistente);
    }

    @DeleteMapping("/{id}")
    public void deletarproduto(@PathVariable Long id){
        produtoService.deletarProduto(id);
    }

    @GetMapping("/{id}")
    public Produto buscarProduto(@PathVariable Long id) {
        return produtoService.buscarPorId(id);
    }
    
}
