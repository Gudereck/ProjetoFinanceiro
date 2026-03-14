package Financeiro.ProjetoFinanceiro.repository;

import Financeiro.ProjetoFinanceiro.model.Receita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// Tem que terminar com <Receita, Long>
public interface ReceitaRepository extends JpaRepository<Receita, Long> {
}