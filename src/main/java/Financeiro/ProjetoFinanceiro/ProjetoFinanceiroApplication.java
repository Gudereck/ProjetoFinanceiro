package Financeiro.ProjetoFinanceiro;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ProjetoFinanceiroApplication extends Application {

    // Esta variável vai guardar o "motor" do Spring Boot rodando
    private ConfigurableApplicationContext springContext;

    // PASSO 1: O init() roda antes da tela aparecer.
    // É aqui que nós ligamos o servidor, o banco de dados e a sua API.
    @Override
    public void init() {
        springContext = SpringApplication.run(ProjetoFinanceiroApplication.class);
    }

    // PASSO 2: O start() é onde nós desenhamos a janela do JavaFX
    @Override
    public void start(Stage palcoPrincipal) throws Exception {
        // Aponta para o seu arquivo de design que criamos na pasta resources
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/receita-view.fxml"));

        // A MÁGICA: Isso ensina o JavaFX a pedir para o Spring Boot criar os
        // controladores da tela. Isso vai permitir usar banco de dados na tela depois!
        fxmlLoader.setControllerFactory(springContext::getBean);

        // Carrega o FXML e coloca na Cena
        Parent root = fxmlLoader.load();
        Scene cena = new Scene(root, 350, 400);

        palcoPrincipal.setTitle("Controle Financeiro PV");
        palcoPrincipal.setScene(cena);
        palcoPrincipal.show();
    }

    // PASSO 3: O stop() roda quando você clica no "X" para fechar a janela
    @Override
    public void stop() {
        springContext.close(); // Desliga o Spring Boot
        Platform.exit();       // Desliga o JavaFX
    }

    // O main agora chama o "launch" do JavaFX, que vai acionar os passos 1, 2 e 3.
    public static void main(String[] args) {
        Application.launch(args);
    }
}