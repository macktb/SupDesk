package ml.supmanagement.supdesk.app.controller;

import io.github.palexdev.materialfx.css.themes.MFXThemeManager;
import io.github.palexdev.materialfx.css.themes.Themes;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import ml.supmanagement.supdesk.app.MainApp;
import ml.supmanagement.supdesk.app.model.AppUtil;
import org.kordamp.bootstrapfx.BootstrapFX;
import org.springframework.stereotype.Controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */

@Controller
public  class ContentController implements Initializable {
    @FXML
    private StackPane content;

    private AnchorPane registration;
    private StackPane fxmlDocument, login;

    private Thread thSplash;
    private MainApp app;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        FXMLLoader splashLoader = new FXMLLoader(getClass().getResource("/templates/splash.fxml"));
        FXMLLoader fxmlDocumentLoader = new FXMLLoader(getClass().getResource("/templates/gui.fxml"));
        try {
            AnchorPane splash = splashLoader.load();
            SplashController splashController = splashLoader.getController();

//            fxmlDocumentLoader.setControllerFactory(aClass -> MainApp.getApplicationContext().getBean(aClass));
            fxmlDocument = fxmlDocumentLoader.load();
            AppUtil.setContainer(this);

            setNode(splash);
            thSplash = new Thread(() -> {
                double progress = 0;
                while (progress <= 1) {
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    progress += 0.01;
                    splashController.setProgress(progress);
                }

                Platform.runLater(() ->{
                    MainApp.getPrimaryStage().hide();
//                    MainApp.getPrimaryStage().show();
                    newStage();
//                    loadGui();
                });
                thSplash.stop();
                thSplash = null;
            });
            thSplash.start();
//            Platform.runLater(this::loadGui);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    //Set selected node to a content holderAAA
    private void setNode(Node node) {
        content.getChildren().clear();
        content.getChildren().add(node);
        FadeTransition ft = new FadeTransition(Duration.millis(10));
        ft.setNode(node);
        ft.setFromValue(0.1);
        ft.setToValue(1);
        ft.setCycleCount(1);
        ft.setAutoReverse(false);
        ft.play();
    }

    public void loadLogin() {
        setNode(login);
    }

    public void loadGui() {
        setNode(fxmlDocument);
        MainApp.getPrimaryStage().sizeToScene();
    }

    public void setApp(MainApp app) {
        this.app = app;
    }

    public void newStage() {
        try {
            FXMLLoader fxmlDocumentLoader = new FXMLLoader(getClass().getResource("/templates/gui.fxml"));
            fxmlDocument = fxmlDocumentLoader.load();
            GuiController guiController = fxmlDocumentLoader.getController();
//            guiController.setConfig(MainApp.readConfig()); // UPDATE CONFIG
            guiController.setMainApp(app);

            /*FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("/templates/content.fxml"));
            Parent root = fxmlLoader.load();
            ContentController controller = fxmlLoader.getController();
            controller.setApp(app);*/
            Scene scene = new Scene(fxmlDocument);
            MFXThemeManager.addOn(scene, Themes.DEFAULT, Themes.LEGACY); // to manage a bug with MFXTextField
            scene.getStylesheets().add(BootstrapFX.bootstrapFXStylesheet());
            Stage stage = new Stage();
            MainApp.setPrimaryStage(stage);
            MainApp.getPrimaryStage().setTitle("Sup'Desk");
            MainApp.getPrimaryStage().setScene(scene);
//            MainApp.getPrimaryStage().initStyle(StageStyle.UNDECORATED);
//        MainApp.primaryStage.sizeToScene();
            MainApp.getPrimaryStage().centerOnScreen();
            MainApp.getPrimaryStage().getIcons().add(new Image("/static/images/logo_sup_without.png"));
            MainApp.getPrimaryStage().show();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
