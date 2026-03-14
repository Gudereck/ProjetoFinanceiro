package Financeiro.ProjetoFinanceiro.view;

import Financeiro.ProjetoFinanceiro.model.Receita;
import Financeiro.ProjetoFinanceiro.repository.ReceitaRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class ReceitaViewController {

    @FXML
    private TextField campoDescricao;

    @FXML
    private TextField campoValor;

    @FXML
    private Label labelMensagem;

    // A MÁGICA: Pedimos ao Spring para trazer o nosso "comunicador" do banco de dados
    @Autowired
    private ReceitaRepository repository;

        @FXML
        public void clicouNoBotaoSalvar(ActionEvent event) {
            String descricao = campoDescricao.getText();
            String valorTexto = campoValor.getText();

            try {
                double valorConvertido = Double.parseDouble(valorTexto);

                // Como a sua classe Receita agora usa LocalDate, nós mandamos o LocalDate puro
                // Em vez de formatar como String, mandamos o objeto de data direto:
                LocalDate dataHoje = LocalDate.now();

                // Agora sim! O construtor tem 3 parâmetros e bate perfeitamente com a classe.
                Receita novaReceita = new Receita(descricao, valorConvertido, dataHoje);

                repository.save(novaReceita);

                labelMensagem.setText("Salvo no banco com sucesso: " + descricao);
                labelMensagem.setStyle("-fx-text-fill: green;");
                campoDescricao.clear();
                campoValor.clear();

            } catch (NumberFormatException e) {
                labelMensagem.setText("Erro: O valor deve ser apenas números!");
                labelMensagem.setStyle("-fx-text-fill: red;");
            }
        }
}