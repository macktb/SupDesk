package ml.supmanagement.supdesk.app.model;

import javax.persistence.Entity;
import javax.persistence.OneToMany;
import java.time.LocalDate;
import java.util.List;

/**
 * @author Mack_TB
 * @since 11/10/2023
 * @version 1.0.0
 */

@Entity
public class Employee extends User {
    private String username;
    private String password;
    private String function;
    @OneToMany(mappedBy = "user")
    private List<Computer> computers;
    @OneToMany(mappedBy = "employee")
    private List<Rent> rents;

    public Employee() {
        super();
    }

    public Employee(String firstName, String lastName, String username, String password, String function) {
        super(firstName, lastName);
        this.username = username;
        this.password = password;
        this.function = function;
    }

    public Employee(String firstName, String lastName, LocalDate birthday, char sex, String username, String password, String function) {
        super(firstName, lastName, birthday, sex);
        this.username = username;
        this.password = password;
        this.function = function;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFunction() {
        return function;
    }

    public void setFunction(String function) {
        this.function = function;
    }

    public List<Computer> getComputers() {
        return computers;
    }

    public void setComputers(List<Computer> computers) {
        this.computers = computers;
    }

    public List<Rent> getRents() {
        return rents;
    }

    public void setRents(List<Rent> rents) {
        this.rents = rents;
    }

    @Override
    public String toString() {
        return username + " (" + function + ")";
    }
}
