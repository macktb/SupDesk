package ml.supmanagement.desktopapp.controller;

import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import io.github.palexdev.materialfx.controls.MFXDatePicker;
import io.github.palexdev.materialfx.controls.MFXTextField;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import ml.supmanagement.desktopapp.model.*;
import net.synedra.validatorfx.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

/**
 * @author Mack_TB
 * @since 17/09/2023
 * @version 1.0.0
 */

@Controller
public class SellDialogController implements Initializable {
    @FXML
    private Label lbTitle;
    @FXML
    private MFXTextField tfMark;

    @FXML
    private MFXTextField tfSerialNumber;

    @FXML
    private MFXTextField tfPrice;

    @FXML
    private MFXTextField tfUser;

    @FXML
    private HBox hbPayment;
    @FXML
    private HBox hbRental;
    @FXML
    private MFXComboBox<String> cbSellType;
    @FXML
    private MFXComboBox<PaymentPlan> cbPaymentPlan;
    @FXML
    private MFXComboBox<Integer> cbAdvance;

    @FXML
    private MFXDatePicker dpRentalStartDate;
    @FXML
    private MFXDatePicker dpRentalEndDate;

    @FXML
    private MFXButton btnValid;

    private MFXStageDialog stageDialog;
//    private final Validator validator = new Validator();
    private final StudentService studentService;
    private final ComputerService computerService;
    private final PaymentPlanService paymentPlanService;
    private List<PaymentPlan> paymentPlans;

    @Autowired
    public SellDialogController(StudentService studentService, ComputerService computerService, PaymentPlanService paymentPlanService) {
        this.studentService = studentService;
        this.computerService = computerService;
        this.paymentPlanService = paymentPlanService;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cbPaymentPlan.setVisible(false);
        cbAdvance.setVisible(false);
        cbSellType.setOnAction(actionEvent -> {
            String value = cbSellType.getValue();
            cbPaymentPlan.setVisible(value.equals("Par tranche"));
            cbAdvance.setVisible(value.equals("Par tranche"));
            if (value.equals("Par tranche")) {
                long price = Long.parseLong(tfPrice.getText());
                paymentPlans = paymentPlanService.findPaymentPlanByAmount(price);
                if (paymentPlans.isEmpty()) {
                    cbPaymentPlan.setFloatingText(null);
                    cbPaymentPlan.setPromptText("Pas de Plan pour " + price);
                    cbAdvance.setVisible(false);
                } else {
                    cbPaymentPlan.setFloatingText("Plan de paiement");
                    cbPaymentPlan.setItems(FXCollections.observableArrayList(paymentPlans));
                }
            } /*else {
                //TODO
//                validator.validate();
                btnValid.disableProperty().bind();
            }*/
        });
        /*validateInput();
        btnValid.disableProperty().bind(validator.containsWarningsProperty());*/
    }



    @FXML
    void handleCancel(ActionEvent event) {
        stageDialog.close();
    }

    @FXML
    void handleValid(ActionEvent event) {
        String serialNumber = tfSerialNumber.getText();
        String mark = tfMark.getText();
        long matricule = Long.parseLong(tfUser.getText());
        String content;
        if (lbTitle.getText().equals("Vente")) {
            if (cbSellType.getValue() != null && cbSellType.getValue().equals("Par tranche")) {
                PaymentPlan paymentPlan = cbPaymentPlan.getValue();
                int advance = cbAdvance.getValue();
                this.computerService.updateComputer(serialNumber, matricule, paymentPlan, advance);
                System.out.println("slice payment effectué avec succès");
            } else {
                this.computerService.updateComputer(serialNumber, matricule);
                System.out.println("fully payment effectué avec succès!");
            }
            content = "Vente effectuée avec succès !";
        } else { // Location
            LocalDate rentStartDate = dpRentalStartDate.getValue();
            LocalDate rentEndDate = dpRentalEndDate.getValue();
            this.computerService.rentComputer(serialNumber, matricule, rentStartDate, rentEndDate);
            content = "Location effectuée avec succès !";
        }
        stageDialog.close();
        AppUtil.getSellController().loadTableStock(mark);
        AppUtil.getGuiController().showNotification(content);
    }

    public MFXButton getBtnValid() {
        return btnValid;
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

    public MFXTextField getTfUser() {
        return tfUser;
    }

    public void setTfUser(MFXTextField tfUser) {
        this.tfUser = tfUser;
    }

    public MFXComboBox<String> getCbSellType() {
        return cbSellType;
    }

    public MFXComboBox<PaymentPlan> getCbPaymentPlan() {
        return cbPaymentPlan;
    }

    public MFXComboBox<Integer> getCbAdvance() {
        return cbAdvance;
    }

    public void setStageDialog(MFXStageDialog stageDialog) {
        this.stageDialog = stageDialog;
    }

    public Label getLbTitle() {
        return lbTitle;
    }

    public void setLbTitle(Label lbTitle) {
        this.lbTitle = lbTitle;
    }

    public HBox getHbPayment() {
        return hbPayment;
    }

    public HBox getHbRental() {
        return hbRental;
    }

    public MFXDatePicker getDpRentalStartDate() {
        return dpRentalStartDate;
    }
}
