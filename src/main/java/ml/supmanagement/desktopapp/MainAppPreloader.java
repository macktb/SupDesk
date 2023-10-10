package ml.supmanagement.desktopapp;

import javafx.application.Preloader;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import ml.supmanagement.desktopapp.controller.SplashController;
import ml.supmanagement.desktopapp.model.AppUtil;

public class MainAppPreloader extends Preloader {
    private Stage preloaderStage;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader splashLoader = new FXMLLoader(getClass().getResource("/templates/splash.fxml"));
        AnchorPane splash = splashLoader.load();
/*        SplashController splashController = splashLoader.getController();
        AppUtil.setSplashController(splashController);*/
        preloaderStage = stage;
        Scene scene = new Scene(splash);
        preloaderStage.setScene(scene);
        preloaderStage.initStyle(StageStyle.UNDECORATED);
        preloaderStage.show();
    }

    @Override
    public void handleStateChangeNotification(StateChangeNotification stateChangeNotification) {
        if (stateChangeNotification.getType() == StateChangeNotification.Type.BEFORE_START) {
            preloaderStage.hide();
        }
    }
}
