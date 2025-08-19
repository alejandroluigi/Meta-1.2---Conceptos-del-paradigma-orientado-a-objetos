import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label label = new Label("Hola, JavaFX!"); // Un nodo
        StackPane root = new StackPane(); // Contenedor principal
        root.getChildren().add(label); // Añadir el nodo al contenedor

        Scene scene = new Scene(root, 300, 250); // Crear la escena

        primaryStage.setTitle("Mi Primera Aplicación JavaFX"); // Configurar el título
        primaryStage.setScene(scene); // Establecer la escena en la ventana
        primaryStage.show(); // Mostrar la ventana
    }

    public static void main(String[] args) {
        launch(args); // Iniciar la aplicación
    }
}