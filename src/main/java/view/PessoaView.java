package view;

import controller.PessoaController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Pessoa;

public class PessoaView {

    private final Stage stage;
    private final TextField campoNome = criarCampo("Digite o nome");
    private final TextField campoCpf = criarCampo("Digite o CPF");
    private final TextField campoEmail = criarCampo("Digite o e-mail");
    private final TextField campoTelefone = criarCampo("Digite o telefone");
    private final Button botaoSalvar = new Button("Salvar");
    private final Button botaoCancelar = new Button("Cancelar");
    private final Button botaoListar = new Button("Listar");
    private final TableView<Pessoa> tabelaPessoas = new TableView<>();

    public PessoaView(Stage stage) {
        this.stage = stage;
        configurarTabela();
        configurarEventos();
    }

    public void mostrar() {
        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(8);
        formulario.setAlignment(Pos.CENTER);
        formulario.add(new Label("Nome:"), 0, 0);
        formulario.add(campoNome, 1, 0);
        formulario.add(new Label("CPF:"), 0, 1);
        formulario.add(campoCpf, 1, 1);
        formulario.add(new Label("E-mail:"), 0, 2);
        formulario.add(campoEmail, 1, 2);
        formulario.add(new Label("Telefone:"), 0, 3);
        formulario.add(campoTelefone, 1, 3);

        HBox botoes = new HBox(10, botaoSalvar, botaoCancelar, botaoListar);
        botoes.setAlignment(Pos.CENTER);

        VBox raiz = new VBox(15, formulario, botoes, tabelaPessoas);
        raiz.setPadding(new Insets(15));

        Scene scene = new Scene(raiz, 650, 430);
        stage.setTitle("Trabalho 3 - Cadastro de Pessoas MVC");
        stage.setScene(scene);
        stage.show();
    }

    private void configurarEventos() {
        PessoaController controller = new PessoaController(this);
        botaoSalvar.setOnAction(event -> controller.salvarPessoa());
        botaoCancelar.setOnAction(event -> controller.limparCampos());
        botaoListar.setOnAction(event -> controller.listarPessoas());
    }

    private void configurarTabela() {
        TableColumn<Pessoa, String> colunaNome = criarColuna("Nome", "nome", 150);
        TableColumn<Pessoa, String> colunaCpf = criarColuna("CPF", "cpf", 120);
        TableColumn<Pessoa, String> colunaEmail = criarColuna("E-mail", "email", 200);
        TableColumn<Pessoa, String> colunaTelefone = criarColuna("Telefone", "telefone", 120);

        tabelaPessoas.getColumns().addAll(colunaNome, colunaCpf, colunaEmail, colunaTelefone);
        tabelaPessoas.setPrefHeight(220);
        tabelaPessoas.setPlaceholder(new Label("Nenhuma pessoa cadastrada."));
    }

    private TableColumn<Pessoa, String> criarColuna(String titulo, String propriedade, int largura) {
        TableColumn<Pessoa, String> coluna = new TableColumn<>(titulo);
        coluna.setCellValueFactory(new PropertyValueFactory<>(propriedade));
        coluna.setPrefWidth(largura);
        return coluna;
    }

    private TextField criarCampo(String prompt) {
        TextField campo = new TextField();
        campo.setPromptText(prompt);
        campo.setPrefWidth(300);
        return campo;
    }

    public TextField getCampoNome() {
        return campoNome;
    }

    public TextField getCampoCpf() {
        return campoCpf;
    }

    public TextField getCampoEmail() {
        return campoEmail;
    }

    public TextField getCampoTelefone() {
        return campoTelefone;
    }

    public TableView<Pessoa> getTabelaPessoas() {
        return tabelaPessoas;
    }
}
