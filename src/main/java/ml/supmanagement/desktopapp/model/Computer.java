package ml.supmanagement.desktopapp.model;

import io.github.palexdev.materialfx.controls.MFXButton;
import javafx.scene.control.Tooltip;
import org.kordamp.ikonli.javafx.FontIcon;

import javax.persistence.*;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */
@Entity
public class Computer {
    @Id
    private String serialNumber;
    private String mark;
    private String description;
    private long price;
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
    private boolean isSold;
    private boolean isRented;

    public Computer() {

    }

    public Computer(String serialNumber, String mark, long price) {
        this.serialNumber = serialNumber;
        this.mark = mark;
        this.price = price;
    }

    public Computer(String serialNumber, String mark, long price, Student student) {
        this(serialNumber, mark, price);
        this.student = student;
    }

    public Computer(String serialNumber, String mark, long price, String description) {
        this(serialNumber, mark, price);
        this.description = description;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public boolean isSold() {
        return isSold;
    }

    public void setSold(boolean sold) {
        isSold = sold;
    }

    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean rented) {
        isRented = rented;
    }
}

