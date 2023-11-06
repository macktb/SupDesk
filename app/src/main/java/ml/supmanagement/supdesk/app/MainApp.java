package ml.supmanagement.supdesk.app;

import io.github.palexdev.materialfx.css.themes.MFXThemeManager;
import io.github.palexdev.materialfx.css.themes.Themes;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import ml.supmanagement.supdesk.app.controller.ContentController;
import org.kordamp.bootstrapfx.BootstrapFX;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.update4j.Configuration;
import org.update4j.Update;
import org.update4j.service.Delegate;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */

public class MainApp extends Application implements Delegate {
    private static ConfigurableApplicationContext applicationContext;
    private static Stage primaryStage;
    private Configuration config;

    @Override
    public void init() throws Exception {
//        doUpdate();
        applicationContext = new SpringApplicationBuilder(AppApplication.class).run();
       /* SplashController splashController = new SplashController();
        splashController.trackProgress();*/
    }

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("/templates/content.fxml"));
//        fxmlLoader.setControllerFactory(aClass -> this.applicationContext.getBean(aClass));
        Parent root = fxmlLoader.load();
        ContentController controller = fxmlLoader.getController();
        controller.setApp(this);
        Scene scene = new Scene(root);
        MFXThemeManager.addOn(scene, Themes.DEFAULT, Themes.LEGACY); // to manage a bug with MFXTextField
        scene.getStylesheets().add(BootstrapFX.bootstrapFXStylesheet());
        MainApp.primaryStage = stage;
        MainApp.primaryStage.setTitle("Sup'Desk");
        MainApp.primaryStage.setScene(scene);
        MainApp.primaryStage.initStyle(StageStyle.UNDECORATED);
//        MainApp.primaryStage.sizeToScene();
//        MainApp.primaryStage.centerOnScreen();
        MainApp.primaryStage.getIcons().add(new Image("/static/images/logo_sup_without.png"));
        MainApp.primaryStage.show();
    }

    @Override
    public void stop() throws Exception {
        applicationContext.stop();
        Platform.exit();
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void setPrimaryStage(Stage primaryStage) {
        MainApp.primaryStage = primaryStage;
    }

    public static ConfigurableApplicationContext getApplicationContext() {
        return applicationContext;
    }

    public static void main(String[] args) {
//        LauncherImpl.launchApplication(MainApp.class, MainAppPreloader.class, args);
        launch();
    }

    @Override
    public void main(List<String> list) throws Throwable {
        launch();
    }

    @Override
    public long version() {
        return 0;
    }


   /* private void doUpdate() throws Exception {
        // the temporary location
        Path temp = Paths.get("update");

        // first check if last run made a temp update
        if (Update.containsUpdate(temp)) {
            Update.finalizeUpdate(temp);
        }

        config = readConfig();
//        new Thread(() -> config.launch()).start();
        if (config.requiresUpdate()) {
            config.updateTemp(temp);
        }
    }*/
}