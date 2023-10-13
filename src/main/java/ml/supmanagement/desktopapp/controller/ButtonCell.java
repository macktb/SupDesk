package ml.supmanagement.desktopapp.controller;

import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.dialogs.AbstractMFXDialog;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import io.github.palexdev.materialfx.enums.ScrimPriority;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableView;
import javafx.scene.control.Tooltip;
import javafx.stage.Modality;
import ml.supmanagement.desktopapp.MainApp;
import ml.supmanagement.desktopapp.model.AppUtil;
import ml.supmanagement.desktopapp.model.Computer;
import ml.supmanagement.desktopapp.model.Student;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;

/**
 * @author Mack_TB
 * @since 17/09/2023
 * @version 1.0.0
 */

public class ButtonCell extends TableCell<Computer, Void> {
    private Button actionButton = new Button("Details");

    public ButtonCell(TableView<Computer> tableView) {
        actionButton.setOnAction(actionEvent -> {
            int index = getTableRow().getIndex();
            Computer computer = tableView.getItems().get(index);
            System.out.println("Selected computer : " + computer.getSerialNumber() + " " + computer.getMark());
        });
    }

    public ButtonCell(String  icon, String tooltip, TableView<Computer> tableView) {
        FontIcon fonticon = new FontIcon();
        fonticon.setIconLiteral(icon);
        fonticon.setIconSize(17);
        this.actionButton = new MFXButton("", fonticon);
        this.actionButton.setTooltip(new Tooltip(tooltip));
        this.actionButton.setOnAction(actionEvent -> {
            int index = getTableRow().getIndex();
            Computer c = tableView.getItems().get(index);
            switch (icon) {
                case "eli-edit" -> {
//                    AppUtil.getStockController().showUpdateDialog(c.getSerialNumber(), c.getMark(), c.getPrice(), c.getStudent(), c.getDescription());
                    AppUtil.getStockController().showDialog("Editer", c.getSerialNumber(), c.getMark(), c.getPrice(), (Student) c.getUser(), c.getDescription());
                }
                case "eli-screenshot" -> {
                    System.out.println("Sell");
                    AppUtil.getSellController().showSellDialog(c.getSerialNumber(), c.getMark(), c.getPrice());
                }
                case "eli-certificate" -> {
                    System.out.println("LOuer");
                    AppUtil.getGuiController().showNotification("Louer: bientôt disponible !");
                }
            }
        });
    }
    @Override
    protected void updateItem(Void item, boolean empty) {
        super.updateItem(item, empty);
        if (!empty) {
            setGraphic(actionButton);
        } else {
            setGraphic(null);
        }
    }
}
