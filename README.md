# 💰 Controle Financeiro Pessoal

Um aplicativo desktop de gerenciamento financeiro desenvolvido em Java. Este projeto prático foi criado com o objetivo de estudar e aplicar conceitos de desenvolvimento backend moderno e criação de interfaces gráficas nativas.

## 🚀 O Processo de Aprendizado e Uso de IA

Este projeto tem um significado especial na minha trajetória como estudante de tecnologia. Ele foi desenvolvido com o auxílio de Inteligência Artificial, que atuou como minha tutora particular durante todo o processo. 

Em vez de apenas gerar blocos de código, utilizei a IA para entender o **"porquê"** das coisas. Com esse auxílio, pude aprender na prática:
* Como estruturar um projeto profissional usando **Arquitetura em Camadas** (Model, Repository, Controller).
* Como configurar o **Spring Boot** do zero para gerenciar a injeção de dependências e a comunicação com o banco de dados.
* Como integrar um backend robusto com uma interface gráfica de usuário (**JavaFX** e FXML), separando a lógica visual da regra de negócio.
* Boas práticas de tratamento de erros, mapeamento de entidades com JPA e resolução de problemas comuns (como o ciclo de vida do JavaFX rodando junto com o Spring).

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java 21
* **Backend:** Spring Boot (Web, Data JPA)
* **Frontend:** JavaFX (com FXML para design de telas)
* **Banco de Dados:** SQLite (banco relacional leve e embutido)
* **Gerenciamento de Dependências:** Maven

## ⚙️ Estrutura do Projeto

O projeto segue a padronização MVC/Camadas:
* `model`: Representação das entidades do banco de dados (ex: Receita).
* `repository`: Interfaces de comunicação com o SQLite via Spring Data JPA.
* `controller`: Camada que expõe os endpoints e recebe as requisições.
* `view`: Controladores das telas do JavaFX e os arquivos `.fxml` de design.

## 🏃 Como rodar o projeto localmente

1. Certifique-se de ter o **Java 21** e o **Maven** instalados na sua máquina.
2. Clone este repositório:
   ```bash
   git clone [https://github.com/Gudereck/ProjetoFinanceiro.git](https://github.com/Gudereck/ProjetoFinanceiro.git)
Importe o projeto na sua IDE favorita (IntelliJ IDEA recomendado).

Atualize as dependências do Maven.

Importante: Para iniciar a aplicação, não rode pelo arquivo principal do Spring. Execute a aplicação a partir da classe lançadora Main.java (localizada na raiz do pacote principal) para garantir o carregamento correto das bibliotecas visuais do JavaFX.

O banco de dados financas.db será gerado automaticamente na raiz do projeto na primeira execução.

🚧 Próximos Passos
[x] Inserção de Receitas no banco de dados.

[ ] Criação da tabela para visualização das Receitas salvas.

[ ] Módulo de inserção e visualização de Despesas/Gastos.

[ ] Cálculo de saldo final e geração de relatórios simples.
