import javafx.application.Application;
import javafx.stage.Stage;
import view.PessoaView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        PessoaView pessoaView = new PessoaView(stage);
        pessoaView.mostrar();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
