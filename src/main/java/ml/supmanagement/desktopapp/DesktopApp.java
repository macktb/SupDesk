package ml.supmanagement.desktopapp;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * @author Mack_TB
 * @since 7/09/2023
 * @version 1.0.1
 */

public class DesktopApp extends Application {
    private ConfigurableApplicationContext applicationContext;

    @Override
    public void init() throws Exception {
        this.applicationContext = new SpringApplicationBuilder(DesktopAppApplication.class).run();
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(DesktopApp.class.getResource("/templates/main.fxml"));
        fxmlLoader.setControllerFactory(aClass -> this.applicationContext.getBean(aClass));
        Parent root = fxmlLoader.load();

        primaryStage.setTitle("Tasks");
        primaryStage.setScene(new Scene(root, 800, 600));
        primaryStage.show();
    }

    @Override
    public void stop() throws Exception {
        this.applicationContext.close();
        Platform.exit();
    }

   /* public static void main(String[] args) {
        launch(args);
    }*/
}
