package ml.supmanagement.desktopapp.controller;

/*import io.github.palexdev.materialfx.controls.base.AbstractMFXDialog;
import io.github.palexdev.materialfx.controls.enums.DialogType;
import io.github.palexdev.materialfx.controls.factories.MFXDialogFactory;*/
import com.jfoenix.controls.JFXButton;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import io.github.palexdev.materialfx.controls.MFXTextField;
import io.github.palexdev.materialfx.dialogs.AbstractMFXDialog;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
        import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.concurrent.WorkerStateEvent;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
        import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import ml.supmanagement.desktopapp.MainApp;
import ml.supmanagement.desktopapp.model.*;
import net.synedra.validatorfx.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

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
public class SellController implements Initializable {
    @FXML
    private VBox vbRoot;
    @FXML
    private HBox hbAlert;
    @FXML
    private Text textInfo;
    @FXML
    private TableColumn<Computer, Void> tcAllocate;
    @FXML
    private TableColumn<Computer, Void> tcSell;

    @FXML
    private TableColumn<Computer, String> tcMark;

    @FXML
    private TableColumn<Computer, Long> tcPrice;

    @FXML
    private TableColumn<Computer, String> tcSerialNumber;

    @FXML
    private TextField tfSearch;

    @FXML
    private TableView<Computer> tvStock;

    @FXML
    private MFXTextField tfAmount;

    @FXML
    private MFXTextField tfNumberOfMonths;

    @FXML
    private MFXComboBox<PaymentPlan> cbPaymentPlan;
    @FXML
    private JFXButton btnAddPP;

    private GuiController guiController;
    /*private String serialNumber;
    private String mark;
    private double price;*/
    private List<Computer> untakenComputers;
    private final StudentService studentService;
    private final ComputerService computerService;
    private final PaymentPlanService paymentPlanService;
    private List<PaymentPlan> paymentPlans;
    private  Validator validator;

    @Autowired
    public SellController(StudentService studentService, ComputerService computerService, PaymentPlanService paymentPlanService) {
        this.studentService = studentService;
        this.computerService = computerService;
        this.paymentPlanService = paymentPlanService;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        AppUtil.setSellController(this);
        hbAlert.setVisible(false);

        paymentPlans = paymentPlanService.getAllPaymentPlans();
        cbPaymentPlan.setItems(FXCollections.observableArrayList(paymentPlans));
        validator = new Validator();
        validateInput();
        btnAddPP.disableProperty().bind(validator.containsWarningsProperty());

//        loadTableStock();
    }

    private void validateInput() {
        validator.createCheck()
                .dependsOn("amount", tfAmount.textProperty())
                .withMethod(c -> {
                    if (tfAmount.getText().isEmpty() || tfAmount.getText().isBlank()) {
                        c.warn("Montant est obligatoire");
                    } else if (!tfAmount.getText().matches("\\d+")) {
                        c.warn("Montant invalide (doit être un nombre entier)");
                    }
                })
                .decorates(tfAmount)
                .immediate();

        validator.createCheck()
                .dependsOn("numberOfMonths", tfNumberOfMonths.textProperty())
                .withMethod(c -> {
                    if (tfNumberOfMonths.getText().isEmpty() || tfNumberOfMonths.getText().isBlank()) {
                        c.warn("Nombre de mois est obligatoire");
                    } else if (!tfNumberOfMonths.getText().matches("\\d+")) {
                        c.warn("Nombre de mois invalide (doit être un montant)");
                    } else if (!tfAmount.getText().isEmpty() && !paymentPlanService.isPaymentPlanValid(Integer.parseInt(tfNumberOfMonths.getText()),
                            Long.parseLong(tfAmount.getText()))) {
                        c.warn("Nombre de mois invalide:");
                    } else if (!tfAmount.getText().isEmpty() && paymentPlanService.findPaymentPlanByAmountAndNumberOfMonths(
                            Long.parseLong(tfAmount.getText()),
                            Integer.parseInt(tfNumberOfMonths.getText())) != null ) {
                        c.warn("Ce plan existe déjà");
                    }

                })
                .decorates(tfNumberOfMonths)
                .immediate();

    }

    public void loadTableStock(String mark) {
        tcSerialNumber.setCellValueFactory(new PropertyValueFactory<Computer, String>("serialNumber"));
        tcMark.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMark()));
        tcPrice.setCellValueFactory(cellData -> new SimpleLongProperty(cellData.getValue().getPrice()).asObject());
//        tcStudent.setCellValueFactory(new PropertyValueFactory<Computer, Student>("student"));
        tcSell.setCellFactory(param -> new ButtonCell("eli-screenshot", "Vendre", tvStock));
        tcAllocate.setCellFactory(param -> new ButtonCell("eli-certificate", "Louer", tvStock));

        tvStock.getItems().clear();
//        untakenComputers = DB.getInstance().getComputers(mark);
        untakenComputers = computerService.getUntakenComputers(mark);
        tvStock.getItems().addAll(untakenComputers);
    }

    @FXML
    public void handleSearch(ActionEvent event) {
        String mark = tfSearch.getText();
        loadTableStock(mark);
        Task<Void> sleeper = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                textInfo.setText(" "+ untakenComputers.size() +" resultat(s) trouvé");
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
//        tfSearch.clear();
    }

    @FXML
    public void handleAddPP(ActionEvent event) {
        int numberOfMonths = Integer.parseInt(tfNumberOfMonths.getText());
        long amount = Long.parseLong(tfAmount.getText());
        PaymentPlan paymentPlan = paymentPlanService.addPaymentPlan(numberOfMonths, amount);
        cbPaymentPlan.getItems().add(paymentPlan);
        tfNumberOfMonths.clear();
        tfAmount.clear();
        AppUtil.getGuiController().showNotification("Plan de paiement: Ajout effectué avec succès !\n"+ paymentPlan);
    }

    public void setGuiController(GuiController guiController) {
        this.guiController = guiController;
    }

    public void showSellDialog(String serialNumber, String mark, long price) {
        AbstractMFXDialog dialog;
        MFXStageDialog stageDialog;
        SellDialogController controller;
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/templates/sellDialog.fxml"));
            loader.setControllerFactory(aClass -> MainApp.getApplicationContext().getBean(aClass));
            dialog = loader.load();
            controller = loader.getController();
            controller.getTfSerialNumber().setText(serialNumber);
            controller.getTfMark().setText(mark);
            controller.getTfPrice().setText(String.valueOf(price));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        stageDialog = new MFXStageDialog(dialog);
        controller.setStageDialog(stageDialog);
        AppUtil.getGuiController().showDialog(stageDialog, vbRoot);
    }
}
