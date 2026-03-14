package Financeiro.ProjetoFinanceiro.controller;

import Financeiro.ProjetoFinanceiro.model.Receita;
import Financeiro.ProjetoFinanceiro.repository.ReceitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/receitas")
public class ReceitaController {

    @Autowired
    private ReceitaRepository repository;

    @GetMapping
    public List<Receita> listarTodas(){
        return repository.findAll();
    }

    @PostMapping
    public Receita salvar(@RequestBody Receita novaReceita){
        return repository.save(novaReceita);
    }
}
