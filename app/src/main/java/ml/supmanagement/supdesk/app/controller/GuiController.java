package ml.supmanagement.supdesk.app.controller;

import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXIconWrapper;
import io.github.palexdev.materialfx.controls.MFXProgressBar;
import io.github.palexdev.materialfx.controls.MFXSimpleNotification;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialog;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialogBuilder;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import io.github.palexdev.materialfx.enums.NotificationPos;
import io.github.palexdev.materialfx.enums.NotificationState;
import io.github.palexdev.materialfx.enums.ScrimPriority;
import io.github.palexdev.materialfx.factories.InsetsFactory;
import io.github.palexdev.materialfx.notifications.MFXNotificationSystem;
import io.github.palexdev.materialfx.notifications.base.INotification;
import io.github.palexdev.mfxresources.fonts.MFXFontIcon;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.util.Duration;
import ml.supmanagement.supdesk.app.MainApp;
import ml.supmanagement.supdesk.app.model.AppUtil;
import org.update4j.Archive;
import org.update4j.Configuration;
import org.update4j.FileMetadata;
import org.update4j.UpdateOptions;
import org.update4j.inject.Injectable;
import org.update4j.service.UpdateHandler;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.ResourceBundle;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */

public class GuiController implements Initializable, UpdateHandler, Injectable {
    @FXML
    private StackPane root;

    @FXML
    private BorderPane borderPane;

    @FXML
    private Button about;

    @FXML
    private Button update;

    @FXML
    private Button home;

    @FXML
    private Button sell;

    @FXML
    private Button stock;

    @FXML
    private Tooltip tt_about;

    @FXML
    private Tooltip tt_home;

    @FXML
    private Tooltip tt_logout;

    @FXML
    private Tooltip tt_sell;

    @FXML
    private Tooltip tt_stock;
    @FXML
    private StackPane demoPane;

    private GuiController guiController;
    private VBox vbHome, vbStock, vbSell;
    private AnchorPane vbAbout;

    private HomeController homeController;
    private StockController stockController;
    private SellController sellController;

    private MFXGenericDialog dialogContent;
    private MFXStageDialog dialog;

    private MainApp mainApp;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        FXMLLoader homeLoader = new FXMLLoader(getClass().getResource("/templates/home.fxml"));
        FXMLLoader stockLoader = new FXMLLoader(getClass().getResource("/templates/stock.fxml"));
        FXMLLoader sellLoader = new FXMLLoader(getClass().getResource("/templates/sell.fxml"));
        AppUtil.setGuiController(this);

        try {
            vbHome = homeLoader.load();
            homeController = homeLoader.getController();
            homeController.setGuiController(this);

            stockLoader.setControllerFactory(aClass -> MainApp.getApplicationContext().getBean(aClass));
            vbStock = stockLoader.load();
            stockController = stockLoader.getController();
            stockController.setGuiController(this);
//            stockLoader.setControllerFactory(controller -> new StockController(root));

            sellLoader.setControllerFactory(aClass -> MainApp.getApplicationContext().getBean(aClass));
            vbSell = sellLoader.load();
            sellController = sellLoader.getController();
            sellController.setGuiController(this);

            this.dialogContent = MFXGenericDialogBuilder.build().get();
            this.dialog = MFXGenericDialogBuilder.build(dialogContent)
                    .toStageDialogBuilder()
                    .initOwner(MainApp.getPrimaryStage())
                    .initModality(Modality.APPLICATION_MODAL)
                    .setScrimPriority(ScrimPriority.WINDOW)
                    .setScrimOwner(true)
                    .get();
        } catch (IOException e) {
            e.printStackTrace();
        }



        handleHome();
    }

    @FXML
    void handleAction(ActionEvent event) {
        if (event.getSource().equals(home)) {
            handleHome();
        } else if (event.getSource().equals(stock)) {
            handleStock();
        } else if (event.getSource().equals(sell)) {
            handleSell();
        } else if (event.getSource().equals(about)) {
            handleAbout();
        } else if (event.getSource().equals(update)) {
            handleUpdate();
        } else {
            System.out.println("Default");
        }
    }

    public void handleHome() {
        borderPane.setCenter(vbHome);
    }

    public void handleStock() {
        borderPane.setCenter(vbStock);
        AppUtil.getStockController().loadTableStock();
        AppUtil.getStockController().getProgressSpinImport().setProgress(0d);
    }

    public void handleSell() {
        borderPane.setCenter(vbSell);
    }

    public void handleAbout() {
        System.out.println("About: bientôt disponible!");
        showDialog("mfx-info-dialog", "fas-circle-info", "A Propos", "Bientôt disponible !");
    }

    public void handleUpdate() {
//        System.out.println("Update: bientôt disponible!");
//        showDialog("mfx-error-dialog", "fas-circle-xmark", "Mise à jour", "Bientôt disponible !");
//        AppUtil.getGuiController().showNotification("Update: bientôt disponible !");
//        showDialog("mfx-info-dialog", "fas-circle-info", "Mise à jour");
        ProcessBuilder processBuilder;
        try {
            // Launch the new application in a separate process
            processBuilder = new ProcessBuilder("java", "-jar", "update/target/update-0.0.1-SNAPSHOT-shaded.jar");
//            processBuilder = new ProcessBuilder("java", "-jar", "update-0.0.1-SNAPSHOT-shaded.jar");
            Process process = processBuilder.start();

            // Exit the original application
            System.exit(0);
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public void setGuiController(GuiController guiController) {
        this.guiController = guiController;
    }

    public StackPane getRoot() {
        return root;
    }

    private void convertDialogTo(String styleClass) {
        dialogContent.getStyleClass().removeIf(
                s -> s.equals("mfx-info-dialog") || s.equals("mfx-warn-dialog") || s.equals("mfx-error-dialog")
        );

        if (styleClass != null)
            dialogContent.getStyleClass().add(styleClass);
    }
    public void showDialog(String type, String icon, String title, String content) {
        MFXFontIcon mfxFontIcon = new MFXFontIcon(icon, 18);
        this.dialogContent.setHeaderIcon(mfxFontIcon);
        this.dialogContent.setHeaderText(title);

        dialogContent.clearActions();
        this.dialogContent.setContent(new Label(content));
//        this.dialogContent.setContentText(content);
        convertDialogTo(type);
        this.dialog.setDraggable(true);
        this.dialog.setOwnerNode(borderPane);
        this.dialog.showDialog();
    }




    public void showDialog(MFXStageDialog stageDialog, Pane ownerNode) {
        stageDialog.initOwner(MainApp.getPrimaryStage());
        stageDialog.initModality(Modality.APPLICATION_MODAL);
        stageDialog.setOwnerNode(ownerNode);
        stageDialog.setScrimPriority(ScrimPriority.WINDOW);
        stageDialog.setScrimOwner(true);
        stageDialog.showDialog();
    }

    public void showNotification(String content) {
//        MFXNotificationSystem.instance().initOwner(MainApp.getPrimaryStage());
        MFXNotificationSystem.instance()
                .initOwner(MainApp.getPrimaryStage())
                .setAnimated(true)
                .setPosition(NotificationPos.BOTTOM_RIGHT)
                .setCloseAfter(Duration.seconds(5))
                .publish(createNotification(content));
    }

    private INotification createNotification(String content) {
        ExampleNotification notification = new ExampleNotification();
        notification.setContentText(content);
        return notification;
    }

    private static class ExampleNotification extends MFXSimpleNotification {
        private final StringProperty headerText = new SimpleStringProperty("Notification");
        private final StringProperty contentText = new SimpleStringProperty();

        public ExampleNotification() {
//            MFXFontIcon mfxFontIcon = new MFXFontIcon(hicon, 18);
            Image image = new Image("/static/images/logo_sup_without.png");
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(20);
            imageView.setFitHeight(20);
            MFXIconWrapper icon = new MFXIconWrapper(imageView, 32);
            Label headerLabel = new Label();
            Font boldFont = Font.font(headerLabel.getFont().getFamily(), FontWeight.BOLD, headerLabel.getFont().getSize());
            headerLabel.setFont(boldFont);
            headerLabel.textProperty().bind(headerText);
            MFXIconWrapper readIcon = new MFXIconWrapper("fas-eye", 16, 32);
            ((MFXFontIcon) readIcon.getIcon()).descriptionProperty().bind(Bindings.createStringBinding(
                    () -> (getState() == NotificationState.READ) ? "fas-eye" : "fas-eye-slash",
                    notificationStateProperty()
            ));
            StackPane.setAlignment(readIcon, Pos.CENTER_RIGHT);
            StackPane placeHolder = new StackPane(readIcon);
            placeHolder.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(placeHolder, Priority.ALWAYS);
            HBox header = new HBox(10, icon, headerLabel, placeHolder);
            header.setAlignment(Pos.CENTER_LEFT);
            header.setPadding(InsetsFactory.of(5, 0, 5, 0));
            header.setMaxWidth(Double.MAX_VALUE);

            Label contentLabel = new Label();
            contentLabel.getStyleClass().add("content");
            contentLabel.textProperty().bind(contentText);
            contentLabel.setWrapText(true);
            contentLabel.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
            contentLabel.setAlignment(Pos.TOP_LEFT);
            /*MFXButton action1 = new MFXButton("Action 1");
            MFXButton action2 = new MFXButton("Action 2");
            HBox actionsBar = new HBox(15, action1, action2);
            actionsBar.getStyleClass().add("actions-bar");
            actionsBar.setAlignment(Pos.CENTER_RIGHT);
            actionsBar.setPadding(InsetsFactory.all(5));*/
            BorderPane container = new BorderPane();
            container.getStyleClass().add("notification");
            container.setTop(header);
            container.setCenter(contentLabel);
//            container.setBottom(actionsBar);
            container.getStylesheets().add("static/css/ExampleNotification.css");
            container.setMinHeight(200);
            container.setMinWidth(400);
            container.setMaxWidth(400);

            setContent(container);
        }

        public String getHeaderText() {
            return headerText.get();
        }

        public StringProperty headerTextProperty() {
            return headerText;
        }

        public void setHeaderText(String headerText) {
            this.headerText.set(headerText);
        }

        public String getContentText() {
            return contentText.get();
        }

        public StringProperty contentTextProperty() {
            return contentText;
        }

        public void setContentText(String contentText) {
            this.contentText.set(contentText);
        }
    }



    public void setMainApp(MainApp mainApp) {
        this.mainApp = mainApp;
    }
}
