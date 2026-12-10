package com.shiloh.pdv;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

import java.io.IOException;

import static javafx.application.Application.launch;

public class Main extends Application {
    private static Scene scene;

    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("Principal"));
        stage.setScene(scene);
        stage.setTitle("Shiloh Store");
        stage.setFullScreenExitHint("Aperte F11 para sair do modo tela cheia.");
        stage.setMaximized(false);
        Application.setUserAgentStylesheet(getClass().getResource("/com/shiloh/pdv/styles/primer-dark.css").toExternalForm());

        scene.setOnKeyPressed(event -> {
            if(event.getCode() == KeyCode.F11) {
                stage.setFullScreen(!stage.isFullScreen());
            }
        });

        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
