package ml.supmanagement.supdesk.app.controller;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextArea;
import io.github.palexdev.materialfx.beans.NumberRange;
import io.github.palexdev.materialfx.controls.MFXCheckListView;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import io.github.palexdev.materialfx.controls.MFXProgressSpinner;
import io.github.palexdev.materialfx.controls.MFXTextField;
import io.github.palexdev.materialfx.controls.cell.MFXCheckListCell;
import io.github.palexdev.materialfx.dialogs.AbstractMFXDialog;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.concurrent.WorkerStateEvent;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import ml.supmanagement.supdesk.app.MainApp;
import ml.supmanagement.supdesk.app.model.*;
import net.synedra.validatorfx.Validator;
import org.springframework.batch.core.BatchStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */

@Controller
public class StockController implements Initializable {

    @FXML
    private VBox vbRoot;

    @FXML
    private AnchorPane apaneDetails;
    @FXML
    private AnchorPane apaneImport;

    @FXML
    private HBox hbAlert;
    @FXML
    private Text textAlert;

    @FXML
    private JFXButton btnPay;
    @FXML
    private JFXButton btnEndRental;

    @FXML
    private MFXProgressSpinner progressSpinImport;
    @FXML
    private MFXComboBox<String> cbUser;

    @FXML
    private TableView<Computer> tvStock;

    @FXML
    private TableColumn<Computer, String> tcMark;

    @FXML
    private TableColumn<Computer, Long> tcPrice;

    @FXML
    private TableColumn<Computer, String> tcSerialNumber;

    @FXML
    private TableColumn<Computer, User> tcUser;

    @FXML
    private TableColumn<Computer, Long> tcPaidAmount;
    @FXML
    private TableColumn<Computer, Long> tcRentalCount;

    @FXML
    private TableColumn<Computer, Void> tcUpdate;

    @FXML
    private Label numberOfSoldComputer;
    @FXML
    private Label numberOfRentedComputer;
    @FXML
    private Label numberOfUnassignedComputer;
    @FXML
    private Label numberOfMachines;

    @FXML
    private Label lbBirthday;

    @FXML
    private Label lbMark;

    @FXML
    private Label lbNames;

    @FXML
    private Label lbPrice;

    @FXML
    private Label lbSerialNumber;

    @FXML
    private Text tDescription;

    @FXML
    private Label lbServiceType;

    @FXML
    private MFXCheckListView<Payment> lvPayment;
    @FXML
    private MFXCheckListView<Rent> lvRental;

    @FXML
    private JFXTextArea taPathFile;

    private GuiController guiController;
    private Student student;
    private Employee employee;

//    private final StudentService studentService;
    private final ComputerService computerService;
    private final PaymentService paymentService;
    private final RentService rentService;
    private List<Payment> payments;
    private List<Rent> rentals;
    private File selectedFile;

    @Autowired
    public StockController(/*StudentService studentService,*/ ComputerService computerService, PaymentService paymentService, RentService rentService) {
//        this.studentService = studentService;
        this.computerService = computerService;
        this.paymentService = paymentService;
        this.rentService = rentService;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        AppUtil.setStockController(this);
        hbAlert.setVisible(false);
        resetDetails();
        tcRentalCount.setVisible(false);
        btnEndRental.setVisible(false);
        cbUser.setOnAction(actionEvent -> {
            if (cbUser.getValue().equals("Employé")) {
                tcUser.setText("ÉMPLOYÉ");
                tcRentalCount.setVisible(true);
                tcPaidAmount.setVisible(false);
                lbServiceType.setText("Locations");
                btnEndRental.setVisible(true);
                btnPay.setVisible(false);
                lvRental.toFront();
            } else { // Etudiant
                tcUser.setText("ÉTUDIANT");
                tcRentalCount.setVisible(false);
                tcPaidAmount.setVisible(true);
                lbServiceType.setText("Paiements");
                btnEndRental.setVisible(false);
                btnPay.setVisible(true);
                lvPayment.toFront();
            }
            loadTableStock();
        });
        tvStock.getItems().clear();
        tvStock.getSelectionModel().selectedItemProperty().addListener(
                (ObservableValue<? extends Computer> observable,
                 Computer oldValue,
                 Computer newValue) -> {
                    if (newValue == null) {
                        return;
                    }

                    if (!tvStock.getSelectionModel().isCellSelectionEnabled()) {
                        lbSerialNumber.setText(newValue.getSerialNumber());
                        lbMark.setText(newValue.getMark());
                        lbPrice.setText("" + newValue.getPrice());
                        tDescription.setText(newValue.getDescription());

                        if (newValue.getUser() != null) {
                            if (newValue.getUser() instanceof Student) {
                                student = (Student) newValue.getUser();
                                lbNames.setText(String.valueOf(student));
                                lbBirthday.setText(String.valueOf(student.getBirthday()));
                                payments = paymentService.getPaymentByStudentAndComputer(student, newValue);
                                lvPayment.setItems(FXCollections.observableArrayList(payments));
                                disablePaid();
                            } else { // Employee
                                System.out.println("Employee");
                                employee = (Employee) newValue.getUser();
                                lbNames.setText(String.valueOf(employee));
                                lbBirthday.setText(String.valueOf(employee.getBirthday()));
                            }
                        } else {
                            lbNames.setText("");
                            lbBirthday.setText("");
                            lvPayment.getItems().clear();
                            if (lvPayment.getItems() != null) {
                                lvPayment.getItems().clear();
                            }
                            lvRental.getItems().clear();
                            if (lvRental.getItems() != null) {
                                lvRental.getItems().clear();
                            }

                        }
                        rentals = rentService.getRentByComputer(newValue);
                        lvRental.setItems(FXCollections.observableArrayList(rentals));
                        disableRentals();
                        showPaneDetail(apaneDetails);
                    }
                }
        );

        loadTableStock();
        progressSpinImport.getRanges1().add(NumberRange.of(0.0, 0.30));
        progressSpinImport.getRanges2().add(NumberRange.of(0.31, 0.60));
        progressSpinImport.getRanges3().add(NumberRange.of(0.61, 1.0));
    }

    public void resetDetails() {
        lbSerialNumber.setText("");
        lbMark.setText("");
        lbPrice.setText("");
        tDescription.setText("");
        lbNames.setText("");
        lbBirthday.setText("");
//        lvPayment.setItems(null);
    }

    // not used
    public void showUpdateDialog(String serialNumber, String mark, long price, Student student, String description) {
        AbstractMFXDialog dialog;
        MFXStageDialog stageDialog;
        UpdateDialogController controller;
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/templates/updateDialog.fxml"));
            loader.setControllerFactory(aClass -> MainApp.getApplicationContext().getBean(aClass));
            dialog = loader.load();
            controller = loader.getController();
            controller.getTfSerialNumber().setText(serialNumber);
            controller.getTfSerialNumber().setDisable(true);
            controller.getTfMark().setText(mark);
            controller.getTfPrice().setText(String.valueOf(price));
            controller.getTaDescription().setText(description);
            if (student != null) {
                controller.getTfStudent().setText(String.valueOf(student.getMatricule()));
            }
//            controller.getTfUser().setDisable(true);

        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        stageDialog = new MFXStageDialog(dialog);
        controller.setStageDialog(stageDialog);
        AppUtil.getGuiController().showDialog(stageDialog, vbRoot);
    }

    public void showDialog(String type, String serialNumber, String mark, long price, Student student, String description) {
        AbstractMFXDialog dialog;
        MFXStageDialog stageDialog;
        UpdateDialogController controller;
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/templates/updateDialog.fxml"));
            loader.setControllerFactory(aClass -> MainApp.getApplicationContext().getBean(aClass));
            dialog = loader.load();
            controller = loader.getController();
            Validator validator = new Validator();
            controller.getBtnValid().disableProperty().bind(validator.containsWarningsProperty());
            if (type.equals("Ajouter")) {
                controller.getLbTitle().setText("Ajouter");
                validateInput(validator, controller.getTfMark(), controller.getTfPrice(), controller.getTfSerialNumber());
                controller.getTfStudent().setVisible(false);
            } else { // Editer
                controller.getLbTitle().setText("Editer");
                validateInput(validator, controller.getTfMark(), controller.getTfPrice());
                controller.getTfSerialNumber().setText(serialNumber);
                controller.getTfSerialNumber().setDisable(true);
                controller.getTfMark().setText(mark);
                controller.getTfPrice().setText(String.valueOf(price));
                controller.getTaDescription().setText(description);
                controller.getTfStudent().setVisible(true);
            }

            if (student != null) {
                controller.getTfStudent().setText(String.valueOf(student.getMatricule()));
            }

        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        stageDialog = new MFXStageDialog(dialog);
        controller.setStageDialog(stageDialog);
        AppUtil.getGuiController().showDialog(stageDialog, vbRoot);
    }

    public void validateInput(Validator validator, MFXTextField tfMark, MFXTextField tfPrice, MFXTextField tfSerialNumber) {
        validateInput(validator, tfMark, tfPrice);
        validator.createCheck()
                .dependsOn("serialNumber", tfSerialNumber.textProperty())
                .withMethod(c -> {
                    String serialNumber = c.get("serialNumber");
                    if (serialNumber.isEmpty() || serialNumber.isBlank()) {
                        c.warn("Numéro de série est obligatoire");
                    } else if (computerService.findComputerBySerialNumber(serialNumber) != null) {
                        c.warn("Numéro de série déjà pris");
                    }
                })
                .decorates(tfSerialNumber)
                .immediate();
    }

    public void validateInput(Validator validator, MFXTextField tfMark, MFXTextField tfPrice/*, JFXTextArea taDescription*/) {
        validator.createCheck()
                .dependsOn("mark", tfMark.textProperty())
                .withMethod(c -> {
                    String mark = c.get("mark");
                    if (mark.isEmpty() || mark.isBlank()) {
                        c.warn("Marque est obligatoire");
                    }
                })
                .decorates(tfMark)
                .immediate();
        validator.createCheck()
                .dependsOn("price", tfPrice.textProperty())
                .withMethod(c -> {
                    if (tfPrice.getText().isEmpty() || tfPrice.getText().isBlank()) {
                        c.warn("Prix est obligatoire");
                    } else if (!tfPrice.getText().matches("\\d+")) {
                        c.warn("Prix invalide (doit être un montant)");
                    }
                })
                .decorates(tfPrice)
                .immediate();
    }

    @FXML
    void handleAdd(ActionEvent event) {
        showDialog("Ajouter", null, null, 0, null, null);
    }

    private void showPaneDetail(AnchorPane apaneDetails) {
        apaneDetails.toFront();
        apaneDetails.setVisible(true);
    }

    @FXML
    void handleImportPane(ActionEvent event) {
        taPathFile.clear();
//        apaneDetails.toBack();
        apaneDetails.setVisible(false);
        apaneImport.toFront();
    }

    @FXML
    void handleLoad(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Sup'Desk - Sélectionner un fichier");
//        fileChooser.setInitialDirectory(new File(System.getProperty("user.home"))); // optional
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("CSV Files", "*.csv")
        ); // optional

        selectedFile = fileChooser.showOpenDialog(MainApp.getPrimaryStage());
        taPathFile.setText(selectedFile.getAbsolutePath());
    }

    @FXML
    void handleImport(ActionEvent event) {
        if (selectedFile != null) {
            System.out.println("Selected file: " + selectedFile.getAbsolutePath());
            BatchStatus bs = computerService.runBatchJob(selectedFile.getAbsolutePath());
            System.out.println(bs);
            loadTableStock();
        } else {
            System.out.println("No file selected.");
        }
    }

    @FXML
    void handlePay(ActionEvent event) {
        Payment payment = null;
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (Integer i : lvPayment.getCells().keySet()) {
            MFXCheckListCell<Payment> cell = lvPayment.getCell(i);
            if (cell.isSelected()) {
                payment = cell.getData();
                payment = paymentService.updatePayment(payment.getId());
                cell.setDisable(true);
                sb.append(payment).append("\n");
                count++;
            }
        }
        loadTableStock();
        if (payment != null) {
            AppUtil.getGuiController().showNotification(
                    "Paiement de " + count + " mois effectué(s) avec succès \n" + payment.getStudent() +"\n" + sb);
        }
    }

    @FXML
    void handleEndRental(ActionEvent event) {
        Rent rent = null;
        for (Integer i : lvRental.getCells().keySet()) {
            MFXCheckListCell<Rent> cell = lvRental.getCell(i);
            if (cell.isSelected()) {
                rent = cell.getData();
                rent = computerService.endComputerRental(rent.getId());
                cell.setDisable(true);
            }
        }
        loadTableStock();
        if (rent != null) {
            AppUtil.getGuiController().showNotification("Location terminée avec succès \n" + rent);
        }
    }

    private void disablePaid() {
        for (Integer i : lvPayment.getCells().keySet()) {
            MFXCheckListCell<Payment> cell = lvPayment.getCell(i);
            Payment payment = cell.getData();
            cell.setDisable(payment.getAmount() != 0);
           /* if (cell.isSelected()) {
                cell.
            }*/
        }
    }

    private void disableRentals() {
        for (Integer i : lvRental.getCells().keySet()) {
            MFXCheckListCell<Rent> cell = lvRental.getCell(i);
            Rent rent = cell.getData();
            cell.setDisable(rent.getRentalEndDate() != null);
        }
    }

    @FXML
    void handlePrint(ActionEvent event) {

    }

    public void loadTableStock() {
        // Define cell value factories for columns
        tcSerialNumber.setCellValueFactory(new PropertyValueFactory<Computer, String>("serialNumber"));
        tcMark.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMark()));
        tcPrice.setCellValueFactory(cellData -> new SimpleLongProperty(cellData.getValue().getPrice()).asObject());
        tcUser.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getUser()));

        if (cbUser.getValue() != null && cbUser.getValue().equals("Employé")) {
            tcRentalCount.setCellValueFactory(cellData -> new SimpleObjectProperty<>(computerService.getRentalCountByComputer(cellData.getValue())));
            tcPaidAmount.setCellValueFactory(cellData -> new SimpleObjectProperty<>(null));
            tvStock.getItems().clear();
            tvStock.getItems().addAll(computerService.getUnsoldComputer());
        } else { // Etudiant
            tcPaidAmount.setCellValueFactory(cellData ->
                    new SimpleObjectProperty<>(paymentService.getPaidAmountByStudentByComputer(
                            cellData.getValue().getUser() instanceof Student ?
                                    (Student) cellData.getValue().getUser() :
                                    null
                            , cellData.getValue()))
            );
            tvStock.getItems().clear();
            tvStock.getItems().addAll(computerService.getUnrentedComputerStudent());
        }
        tcUpdate.setCellFactory(param -> new ButtonCell("eli-edit", "Modifier", tvStock));

//        tvStock.getItems().addAll(computerService.getAllComputers());
        numberOfSoldComputer.setText("" + computerService.getNumberOfSoldComputers());
        numberOfRentedComputer.setText("" + computerService.getNumberOfRentedComputers());
        numberOfUnassignedComputer.setText("" + computerService.getNumberOfUnassignedComputers());
        numberOfMachines.setText("" + computerService.getNumberOfMachines());
    }

    public void handleRefresh(String content) {
        loadTableStock();
        Task<Void> sleeper = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                textAlert.setText(content);
                hbAlert.setVisible(true);
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                }
                return null;
            }
        };
        sleeper.setOnSucceeded(new EventHandler<WorkerStateEvent>() {
            @Override
            public void handle(WorkerStateEvent event) {
                hbAlert.setVisible(false);
            }
        });
        new Thread(sleeper).start();
    }

    public void setGuiController(GuiController guiController) {
        this.guiController = guiController;
    }

    public MFXProgressSpinner getProgressSpinImport() {
        return progressSpinImport;
    }
}
