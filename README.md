# Trabalho 3 - Refatoracao para MVC

Aplicacao Java + JavaFX para cadastro de pessoas, organizada em arquitetura MVC.

## Estrutura

- `Main.java`: classe principal no caminho default.
- `model/Pessoa.java`: classe de modelo com atributos privados, construtores, getters e setters.
- `view/PessoaView.java`: interface grafica com `Scene`, `Stage`, campos, botoes e `TableView`.
- `controller/PessoaController.java`: controle dos eventos dos botoes e comunicacao entre View e Model.

## Funcionalidades

- Cadastro de Nome, CPF, E-mail e Telefone.
- Captura dos dados usando `getText()`.
- Armazenamento em memoria com `ArrayList<Pessoa>`.
- Exibicao dos dados cadastrados em `TableView`.
- Botao Salvar para cadastrar.
- Botao Cancelar para limpar os campos.
- Botao Listar para exibir os registros no console.

## Como executar

Com Java 17 ou superior e Maven instalados:

```bash
mvn javafx:run
```
