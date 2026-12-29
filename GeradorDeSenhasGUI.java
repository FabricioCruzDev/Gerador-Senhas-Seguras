//import java.io.File;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class GeradorDeSenhasGUI extends Application {
    
    @Override
    public void start(Stage stage) {
        
        // Declaração dos elementos
        stage.setTitle("Gerador de senhas");

        Label lblTitle = new Label("Gerador de Senhas\nSeguras");
        lblTitle.getStyleClass().add("title");
               
        Label lblTamanhoSenha = new Label("Tamanho da senha");
        TextField fieldTamanhoSenha = new TextField();
        fieldTamanhoSenha.setPromptText("Digite... ex 8");
        
        Button btnGerarSenha = new Button("Gerar");
        
        Label lblSenhaGerada = new Label("Senha Gerada");
        
        TextArea textResultado = new TextArea();
        textResultado.setEditable(false);
        textResultado.setWrapText(true);
        textResultado.setPrefRowCount(2);
        textResultado.getStyleClass().add("result");
 

          
        // Chamada do método gerar resultado
        btnGerarSenha.setOnAction(event -> {
                String formatedTamanho = fieldTamanhoSenha.getText().trim().replace(",", ".");
            try {
                int tamanho = (int) Math.round(Double.parseDouble(formatedTamanho));
                textResultado.setText(gerarSenha(tamanho));
            } catch (NumberFormatException e) {
                textResultado.setText("ERRO!\nDigite somente números");
                textResultado.getStyleClass().add("error");
            }
        });

      
        VBox layout = new VBox(
            lblTitle,
            lblTamanhoSenha,
            fieldTamanhoSenha,
            btnGerarSenha,
            lblSenhaGerada,
            textResultado);

        Scene scene = new Scene(layout, 400, 450);
        scene.getStylesheets().add("file:///home/fabricio/dev/java_udemy/projetos/geradorSenhasSeguras/style.css");

        stage.setScene(scene);
        stage.show();
    }

    // Cria uma instância da classe IMC para requisitar o resultado
    private String gerarSenha(int tamanho){
        return ProjetoGeradorDeSenhas.gerarSenha(tamanho); 
    }


    public static void main(String[] args) {
        launch(args);
    }
}