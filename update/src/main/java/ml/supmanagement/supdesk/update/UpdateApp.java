package ml.supmanagement.supdesk.update;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.update4j.Configuration;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * @author Mack_TB
 * @since 5/11/2023
 * @version 1.0.0
 */

public class UpdateApp extends Application {
    @Override
    public void start(Stage stage)  {
        FXMLLoader fxmlDocumentLoader = new FXMLLoader(getClass().getResource("update.fxml"));
        Parent fxmlDocument = null;
        try {
            fxmlDocument = fxmlDocumentLoader.load();
            UpdateController updateController = fxmlDocumentLoader.getController();
            updateController.setConfig(readConfig()); // UPDATE CONFIG

            Scene scene = new Scene(fxmlDocument);
//            MainApp.setPrimaryStage(stage);
            stage.setTitle("Sup'Desk - Mise à jour");
            stage.setScene(scene);
            stage.initStyle(StageStyle.UTILITY);
//        MainApp.primaryStage.sizeToScene();
            stage.centerOnScreen();
            stage.getIcons().add(new Image("/static/images/logo_sup_without.png"));
            stage.show();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static void main(String[] args) {
        launch();
    }

    public static Configuration readConfig() throws Exception {
//        URL configUrl = new URL("https://github.com/Rutzno/SupDesk/tree/develop/config.xml");
        URL configUrl = new URL("http://localhost/supdesk/config.xml");

        Configuration config = null;
        try (Reader in = new InputStreamReader(configUrl.openStream(), StandardCharsets.UTF_8)) {
            config = Configuration.read(in);
            System.out.println("Config read successfully !");
        } catch (IOException e) {
            System.err.println("Could not load remote config, falling back to local.");
            try (Reader in = Files.newBufferedReader(Paths.get("config.xml"))) {
                config = Configuration.read(in);
                System.out.println("worked");
            }
        }
        return config;
    }
}
