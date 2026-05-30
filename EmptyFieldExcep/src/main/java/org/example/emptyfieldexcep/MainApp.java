package org.example.emptyfieldexcep;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

    public class MainApp extends Application {

        @Override
        public void start(Stage stage) throws Exception {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("Main-view.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Ejemplo Campo Vacío");
            stage.setScene(scene);
            stage.show();
        }
    }

