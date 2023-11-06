package ml.supmanagement.supdesk.app.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */


public class HomeController implements Initializable {
    @FXML
    private VBox vbHome;
    @FXML
    private VBox vbStock;
    @FXML
    private VBox vbSell;
    @FXML
    private Text home;
    @FXML
    private Text stock;
    @FXML
    private Text sell;
    /*@FXML
        private Label lbHome;
        @FXML
        private JFXButton btnAdd;*/
    private GuiController guiController;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    public void setGuiController(GuiController guiController) {
        this.guiController = guiController;
    }

    public void handleAction(MouseEvent event) {
        if (event.getSource().equals(vbHome)) {
            guiController.handleHome();

        } else if (event.getSource().equals(vbStock)) {
            guiController.handleStock();

        } else if (event.getSource().equals(vbSell)) {
            guiController.handleSell();

        } else {
            System.out.println("Default");
        }
    }
}
