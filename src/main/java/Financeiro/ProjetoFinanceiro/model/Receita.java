package Financeiro.ProjetoFinanceiro.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "receitas")
public class Receita {

    // Voltamos para Long e pedimos para o banco gerar automaticamente (AUTOINCREMENT)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;
    private Double valor;
    private LocalDate data;

    public Receita() {
    }

    // NOVO CONSTRUTOR: Repare que o "id" NÃO ESTÁ AQUI.
    // Quando criamos uma receita nova, não sabemos o ID ainda. O banco que vai nos dizer!
    public Receita(String descricao, Double valor, LocalDate data) {
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
    }

    // --- Getters e Setters ---

    public Long getId() {
        return id;
    }

    // O setId continua aqui, caso o Hibernate precise usar
    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
}