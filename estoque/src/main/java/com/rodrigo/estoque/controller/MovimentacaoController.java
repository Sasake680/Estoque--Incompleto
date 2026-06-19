package com.rodrigo.estoque.controller;

import com.rodrigo.estoque.model.Movimentacao;
import com.rodrigo.estoque.repository.MovimentacaoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoRepository movimentacaoRepository;

    public MovimentacaoController(MovimentacaoRepository movimentacaoRepository){
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @GetMapping
    public List<Movimentacao> listarMovimentacoes(){
        return movimentacaoRepository.findAll();
    }
}
