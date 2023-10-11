package ml.supmanagement.desktopapp.model;

import javax.persistence.Entity;

@Entity
public class Employee extends User {
    private String username;
    private String password;
    private String function;

    public Employee() {
        super();
    }

    public Employee(String firstName, String lastName, String username, String password, String function) {
        super(firstName, lastName);
        this.username = username;
        this.password = password;
        this.function = function;
    }

    @Override
    public String toString() {
        return username + " (" + function + ")";
    }
}
