package ml.supmanagement.supdesk.update;

import io.github.palexdev.materialfx.controls.MFXProgressBar;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;
import org.update4j.Archive;
import org.update4j.Configuration;
import org.update4j.FileMetadata;
import org.update4j.UpdateOptions;
import org.update4j.inject.Injectable;
import org.update4j.service.UpdateHandler;

import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ResourceBundle;

/**
 * @author Mack_TB
 * @since 5/11/2023
 * @version 1.0.0
 */

public class UpdateController implements Initializable, UpdateHandler, Injectable {
    @FXML
    private Label lbStatus;

    @FXML
    private ProgressBar progressBar;

    private Configuration config;
    private BooleanProperty running;
    private volatile boolean abort;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        running = new SimpleBooleanProperty(this, "running");
        lbStatus.setOpacity(0);
        FadeTransition fade = new FadeTransition(Duration.seconds(1.5), lbStatus);
        fade.setToValue(0);

        running.addListener((obs, ov, nv) -> {
            if (nv) {
                fade.stop();
                lbStatus.setOpacity(1);
            } else {
                fade.playFromStart();
                progressBar.setProgress(0);
            }
        });
    }

    @FXML
    void handleUpdate(ActionEvent event) {
        System.out.println("Update...");
        if (running.get()) {
            abort = true;
            return;
        }

        running.set(true);
        lbStatus.setText("Vérification des mises à jour...");

        Task<Boolean> checkUpdates = checkUpdates();
        checkUpdates.setOnSucceeded(evt -> {
            if (!checkUpdates.getValue()) {
                lbStatus.setText("Pas de mises à jour trouvé");
                running.set(false);
            } else {
                Task<Void> doUpdate = new Task<Void>() {
                    @Override
                    protected Void call() throws Exception {
                        Path zip = Paths.get("supDesk-update.zip");
                        if (config.update(UpdateOptions.archive(zip).updateHandler(UpdateController.this)).getException() == null) {
                            Archive.read(zip).install();
                        }
                        return null;
                    }
                };
                run(doUpdate);
            }
        });
        run(checkUpdates);
    }

    private void run(Runnable runnable) {
        Thread runner = new Thread(runnable);
        runner.setDaemon(true);
        runner.start();
    }

    private Task<Boolean> checkUpdates() {
        return new Task<>() {
            @Override
            protected Boolean call() throws Exception {
                config = UpdateApp.readConfig();
                return config.requiresUpdate();
            }
        };
    }

    @Override
    public void updateDownloadFileProgress(FileMetadata file, float frac) throws AbortException {
        Platform.runLater(() -> {
            lbStatus.setText("Téléchargement " + file.getPath().getFileName() + " (" + ((int) (100 * frac)) + "%)");
//            secondaryPercent.set(frac);
        });

        if (abort) {
            throw new AbortException();
        }
//        UpdateHandler.super.updateDownloadFileProgress(file, frac);
    }

    @Override
    public void updateDownloadProgress(float frac) throws Throwable {
        Platform.runLater(() -> progressBar.setProgress(frac));
//        Thread.sleep(100);
    }

    @Override
    public void failed(Throwable t) {
        Platform.runLater(() -> {
            if (t instanceof AbortException)
                lbStatus.setText("Mise à jour annulée");
            else {
                System.err.println("Echoué: " + t.getClass().getSimpleName() + ": " + t.getMessage());
                lbStatus.setText("Echoué: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }
        });
    }

    @Override
    public void succeeded() {
        Platform.runLater(() -> lbStatus.setText("Téléchargement complet"));
    }

    @Override
    public void stop() {
        Platform.runLater(() -> running.set(false));
        abort = false;
    }

    public void setConfig(Configuration config) {
        this.config = config;
    }
}
