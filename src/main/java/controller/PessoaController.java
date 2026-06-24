package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import model.Pessoa;
import view.PessoaView;

import java.util.ArrayList;
import java.util.List;

public class PessoaController {

    private final PessoaView view;
    private final List<Pessoa> listaPessoas = new ArrayList<>();
    private final ObservableList<Pessoa> dadosTabela = FXCollections.observableArrayList();

    public PessoaController(PessoaView view) {
        this.view = view;
        this.view.getTabelaPessoas().setItems(dadosTabela);
    }

    public void salvarPessoa() {
        String nome = view.getCampoNome().getText().trim();
        String cpf = view.getCampoCpf().getText().trim();
        String email = view.getCampoEmail().getText().trim();
        String telefone = view.getCampoTelefone().getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty() || telefone.isEmpty()) {
            mostrarAlerta("Atencao", "Preencha todos os campos antes de salvar.");
            return;
        }

        Pessoa pessoa = new Pessoa(nome, cpf, email, telefone);
        listaPessoas.add(pessoa);
        dadosTabela.add(pessoa);

        System.out.println("Pessoa salva: " + pessoa);
        limparCampos();
    }

    public void limparCampos() {
        view.getCampoNome().clear();
        view.getCampoCpf().clear();
        view.getCampoEmail().clear();
        view.getCampoTelefone().clear();
        view.getCampoNome().requestFocus();
    }

    public void listarPessoas() {
        System.out.println();
        System.out.println("LISTA DE PESSOAS CADASTRADAS");

        if (listaPessoas.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
        } else {
            for (int i = 0; i < listaPessoas.size(); i++) {
                System.out.printf("%d - %s%n", i + 1, listaPessoas.get(i));
            }
        }

        System.out.println("------------------------------");
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
