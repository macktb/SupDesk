package ml.supmanagement.desktopapp.controller;

import io.github.palexdev.materialfx.beans.NumberRange;
import io.github.palexdev.materialfx.controls.MFXProgressBar;
import io.github.palexdev.materialfx.css.themes.MFXThemeManager;
import io.github.palexdev.materialfx.css.themes.Themes;
import io.github.palexdev.materialfx.effects.Interpolators;
import io.github.palexdev.materialfx.utils.AnimationUtils;
import javafx.animation.Animation;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.util.Duration;
import ml.supmanagement.desktopapp.MainApp;
import ml.supmanagement.desktopapp.model.AppUtil;
import org.kordamp.bootstrapfx.BootstrapFX;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */

public class SplashController implements Initializable{

    @FXML
    private ProgressBar progressBar;
    @FXML
    private Label bienvenue;
    @FXML
    private Label chargement;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
//        AppUtil.setSplashController(this);
        progressBar.setProgress(0);
//        System.out.println("..................."+progressBar.getProgress());
    }

    public void setProgress(double prog){
        progressBar.setProgress(prog);
    }

    public void trackProgress() {
        Thread thSplash = new Thread(() -> {
            double progress = 0;
            while (progress <= 1) {
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                progress += 0.01;
                this.setProgress(progress);
            }
        });

        try {
            thSplash.start();
            thSplash.join();

           /* try {
                FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("/templates/content.fxml"));
                Parent root = fxmlLoader.load();
                ContentController controller = fxmlLoader.getController();
//                controller.setApp(app);
                Scene scene = new Scene(root);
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
            } catch (IOException e) {
                throw new RuntimeException(e);
            }*/
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
