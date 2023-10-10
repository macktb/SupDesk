package ml.supmanagement.desktopapp.controller;

import com.jfoenix.controls.JFXTextArea;
import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXTextField;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import ml.supmanagement.desktopapp.model.AppUtil;
import ml.supmanagement.desktopapp.model.Computer;
import ml.supmanagement.desktopapp.model.ComputerService;
import ml.supmanagement.desktopapp.model.StudentService;
import org.springframework.stereotype.Controller;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */

@Controller
public class UpdateDialogController implements Initializable {
    @FXML
    private MFXTextField tfMark;

    @FXML
    private MFXTextField tfSerialNumber;

    @FXML
    private MFXTextField tfPrice;

    @FXML
    private MFXTextField tfStudent;
    @FXML
    private Label lbTitle;

    @FXML
    private JFXTextArea taDescription;
    @FXML
    private MFXButton btnValid;

    private MFXStageDialog stageDialog;
//    private Validator validator;

    private final StudentService studentService;
    private final ComputerService computerService;

    public UpdateDialogController(StudentService studentService, ComputerService computerService) {
        this.studentService = studentService;
        this.computerService = computerService;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        tfStudent.setDisable(true);
    }

    @FXML
    void handleCancel(ActionEvent event) {
        stageDialog.close();
    }

    @FXML
    void handleValid(ActionEvent event) {
        String serialNumber = tfSerialNumber.getText();
        String mark = tfMark.getText();
        long price = Long.parseLong(tfPrice.getText());
        String description = taDescription.getText();
        String content;

        if (lbTitle.getText().equals("Ajouter")) {
            computerService.addComputer(serialNumber, mark, price, description);
            System.out.println("Ajout effectué avec succès");
            content = "Machine ajoutée avec succès.";
            tfSerialNumber.clear();
            tfMark.clear();
            tfPrice.clear();

        } else { // Editer
            this.computerService.updateComputer(serialNumber, mark, price, description);
            content = "Machine modifiée avec succès.";
            System.out.println("Modification effectuée avec succès");
        }

        AppUtil.getStockController().loadTableStock();
        stageDialog.close();
        AppUtil.getStockController().handleRefresh(content);
    }

    public MFXTextField getTfMark() {
        return tfMark;
    }

    public void setTfMark(MFXTextField tfMark) {
        this.tfMark = tfMark;
    }

    public MFXTextField getTfSerialNumber() {
        return tfSerialNumber;
    }

    public void setTfSerialNumber(MFXTextField tfSerialNumber) {
        this.tfSerialNumber = tfSerialNumber;
    }

    public MFXTextField getTfPrice() {
        return tfPrice;
    }

    public void setTfPrice(MFXTextField tfPrice) {
        this.tfPrice = tfPrice;
    }

    public MFXTextField getTfStudent() {
        return tfStudent;
    }

    public void setTfStudent(MFXTextField tfStudent) {
        this.tfStudent = tfStudent;
    }

    public JFXTextArea getTaDescription() {
        return taDescription;
    }

    public Label getLbTitle() {
        return lbTitle;
    }

    public void setLbTitle(Label lbTitle) {
        this.lbTitle = lbTitle;
    }

    public void setStageDialog(MFXStageDialog stageDialog) {
        this.stageDialog = stageDialog;
    }

    public MFXButton getBtnValid() {
        return btnValid;
    }
}
