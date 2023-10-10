package ml.supmanagement.desktopapp.controller;

//import io.github.palexdev.materialfx.controls.MFXStageDialog;
import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import io.github.palexdev.materialfx.controls.MFXTextField;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import ml.supmanagement.desktopapp.model.*;
import net.synedra.validatorfx.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.net.URL;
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
    private MFXTextField tfMark;

    @FXML
    private MFXTextField tfSerialNumber;

    @FXML
    private MFXTextField tfPrice;

    @FXML
    private MFXTextField tfStudent;

    @FXML
    private MFXComboBox<String> cbSellType;
    @FXML
    private MFXComboBox<PaymentPlan> cbPaymentPlan;
    @FXML
    private MFXComboBox<Integer> cbAdvance;
    @FXML
    private MFXButton btnValid;

    private MFXStageDialog stageDialog;
    private final Validator validator = new Validator();
    private final StudentService studentService;
    private final ComputerService computerService;
    private final PaymentPlanService paymentPlanService;
//    private final PaymentService paymentService;
    private List<PaymentPlan> paymentPlans;

    @Autowired
    public SellDialogController(StudentService studentService, ComputerService computerService, PaymentPlanService paymentPlanService/*, PaymentService paymentService*/) {
        this.studentService = studentService;
        this.computerService = computerService;
        this.paymentPlanService = paymentPlanService;
//        this.paymentService = paymentService;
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
        validateInput();
        btnValid.disableProperty().bind(validator.containsWarningsProperty());
    }

    private void validateInput() {
        /*tfStudent.getValidator().add(
                BindingUtils.toProperty(Bindings.createBooleanBinding(() -> !tfStudent.getText().isEmpty() && !tfStudent.getText().isBlank(), tfStudent.textProperty())),
                "Matricule est obligatoire");
        tfStudent.getValidator().add(
                BindingUtils.toProperty(Bindings.createBooleanBinding(() -> tfStudent.getText().matches("\\d+([.,]?\\d+)?"), tfStudent.textProperty())),
                "Matricule invalide (doit être numerique)");
        tfStudent.setValidated(true);*/
        validator.createCheck()
                .dependsOn("matricule", tfStudent.textProperty())
                .withMethod(c -> {
                    if (tfStudent.getText().isEmpty() || tfStudent.getText().isBlank()) {
                        c.warn("Matricule est obligatoire");
                    } else if (!tfStudent.getText().matches("\\d+")) {
                        c.warn("Matricule invalide (doit être numerique)");
                    } else if (studentService.findStudentByMatricule(Long.parseLong(tfStudent.getText())) == null) {
                        c.warn("Matricule inexistant!");
                    } else if (studentService.findStudentByMatricule(Long.parseLong(tfStudent.getText())) != null &&
                            !computerService.hasStudentPaidOldMachines(studentService.findStudentByMatricule(Long.parseLong(tfStudent.getText())))) {
                        c.warn("L'étudiant a déjà un ordi à payer");
                    }
                })
                .decorates(tfStudent)
                .immediate();

        validator.createCheck()
                .dependsOn("sellType", cbSellType.valueProperty())
                .withMethod(c -> {
                    if (cbSellType.getValue() == null) {
                        c.warn("Type de vente est obligatoire");
                    }
                })
                .decorates(cbSellType)
                .immediate();

        validator.createCheck()
                .dependsOn("paymentPlan", cbPaymentPlan.valueProperty())
                .dependsOn("paymentPlanV", cbPaymentPlan.visibleProperty())
                .withMethod(c -> {
                    boolean isVisible = c.get("paymentPlanV");
                    if (isVisible && cbPaymentPlan.getValue() == null) {
                        c.warn("Plan de paiement est obligatoire");
                    }
                })
                .decorates(cbPaymentPlan)
                .immediate();

        validator.createCheck()
                .dependsOn("advance", cbAdvance.valueProperty())
                .dependsOn("advanceV", cbAdvance.visibleProperty())
                .withMethod(c -> {
                    boolean isVisible = c.get("advanceV");
                    if (isVisible && cbAdvance.getValue() == null) {
                        c.warn("Avance est obligatoire");
                    }
                })
                .decorates(cbAdvance)
                .immediate();
    }

    @FXML
    void handleCancel(ActionEvent event) {
        stageDialog.close();
    }

    @FXML
    void handleValid(ActionEvent event) {
        String serialNumber = tfSerialNumber.getText();
        String mark = tfMark.getText();
        long matricule = Long.parseLong(tfStudent.getText());
        if (cbSellType.getValue() != null && cbSellType.getValue().equals("Par tranche")) {
            PaymentPlan paymentPlan = cbPaymentPlan.getValue();
            int advance = cbAdvance.getValue();
            this.computerService.updateComputer(serialNumber, matricule, paymentPlan, advance);
            System.out.println("slice payment effectué avec succès");
        } else {
            this.computerService.updateComputer(serialNumber, matricule);
            System.out.println("fully payment effectué avec succès!");
        }
        stageDialog.close();
        AppUtil.getSellController().loadTableStock(mark);
        AppUtil.getGuiController().showNotification("Vente effectuée avec succès !");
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

    public void setStageDialog(MFXStageDialog stageDialog) {
        this.stageDialog = stageDialog;
    }


}
