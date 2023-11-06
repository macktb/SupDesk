package ml.supmanagement.supdesk.app.model;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * @author Mack_TB
 * @since 11/10/2023
 * @version 1.0.0
 */

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    protected Long id;
    protected String firstName;
    protected String lastName;
    protected LocalDate birthday;
    protected char sex;
    protected String address;
//    protected long contact;

    public User() { }

    public User(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName.toUpperCase();
    }

    public User(String firstName, String lastName, LocalDate birthday, char sex) {
        this(firstName, lastName);
        this.birthday = birthday;
        this.sex = sex;
    }

    public User(String firstName, String lastName, LocalDate birthday, char sex, String address) {
        this(firstName, lastName, birthday, sex);
        this.address = address;
    }

    protected Long getId() {
        return id;
    }

    protected void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public char getSex() {
        return sex;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
