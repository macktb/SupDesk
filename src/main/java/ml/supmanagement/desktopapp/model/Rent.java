package ml.supmanagement.desktopapp.model;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * @author Mack_TB
 * @since 12/10/2023
 * @version 1.0.0
 */

@Entity
public class Rent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate rentalStartDate;
    private LocalDate rentalEndDate;
    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
    @ManyToOne
    @JoinColumn(name = "computer_id")
    private Computer computer;

    public Rent() { }

    public Rent(LocalDate rentalStartDate, Employee employee, Computer computer) {
        this.rentalStartDate = rentalStartDate;
        this.employee = employee;
        this.computer = computer;
    }

    public Rent(LocalDate rentalStartDate, LocalDate rentalEndDate, Employee employee, Computer computer) {
        this.rentalStartDate = rentalStartDate;
        this.rentalEndDate = rentalEndDate;
        this.employee = employee;
        this.computer = computer;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getRentalStartDate() {
        return rentalStartDate;
    }

    public void setRentalStartDate(LocalDate rentalStartDate) {
        this.rentalStartDate = rentalStartDate;
    }

    public LocalDate getRentalEndDate() {
        return rentalEndDate;
    }

    public void setRentalEndDate(LocalDate rentalEndDate) {
        this.rentalEndDate = rentalEndDate;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Computer getComputer() {
        return computer;
    }

    public void setComputer(Computer computer) {
        this.computer = computer;
    }

    @Override
    public String toString() {
        return rentalEndDate == null ?
                id + " " + employee.getUsername() + " D.:" + rentalStartDate :
                id + " " + employee.getUsername() + " D.:" + rentalStartDate + " E.:" + rentalEndDate;
    }
}
