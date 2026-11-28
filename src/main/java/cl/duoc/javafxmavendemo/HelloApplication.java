package cl.duoc.javafxmavendemo;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Guía 2.1.4 - Proyecto JavaFX con Maven.
 *
 * Pasos 5 y 7: primera escena (Stage -> Scene -> nodos) y ciclo de vida
 * de la aplicación (constructor -> init() -> start() -> stop()).
 */
public class HelloApplication extends Application {

    public HelloApplication() {
        System.out.println("constructor: se crea la instancia de la aplicación");
    }

    @Override
    public void init() {
        System.out.println("init(): preparación previa a la interfaz");
    }

    @Override
    public void start(Stage primaryStage) {
        System.out.println("start(): se crea y muestra la interfaz");

        // Nodos
        Label titulo = new Label("Hola JavaFX con Maven");
        Button boton = new Button("Haz clic aquí");

        boton.setOnAction(e -> titulo.setText("La escena está funcionando"));

        // Contenedor raíz del árbol de nodos
        VBox root = new VBox(15, titulo, boton);
        root.setAlignment(Pos.CENTER);

        // Scene = contenido de la ventana; Stage = la ventana
        Scene scene = new Scene(root, 500, 300);
        primaryStage.setTitle("Mi primer proyecto JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @Override
    public void stop() {
        System.out.println("stop(): liberación de recursos antes del cierre");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
