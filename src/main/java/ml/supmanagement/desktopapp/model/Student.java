package ml.supmanagement.desktopapp.model;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */

@Entity
public class Student extends User {
    /*@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long matricule;*/
    /*private String firstName;
    private String lastName;
    private LocalDate birthday;
    private char sex;*/
    private String level; // as L1, L2, ...
    @OneToMany(mappedBy = "student", cascade = CascadeType.DETACH)
    private List<Computer> computers;
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Payment> payments = new ArrayList<>();

    public Student() {
        super();
    }

    /*public Student(Long matricule, String firstName, String lastName, LocalDate birthday) {
        this.matricule = matricule;
        this.firstName = firstName;
        this.lastName = lastName.toUpperCase();
        this.birthday = birthday;
    }*/


//    public Student(Long matricule, String firstName, String lastName, LocalDate birthday, String level) {
//        this(matricule, firstName, lastName.toUpperCase(), birthday);
//        this.level = level;
//    }

    public Student(String firstName, String lastName, LocalDate birthday, char sex, String level) {
        super(firstName, lastName, birthday, sex);
        this.level = level;
    }

   /* public Long getMatricule() {
        return matricule;
    }

    public void setMatricule(Long matricule) {
        this.matricule = matricule;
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
    }*/

    public Long getMatricule() {
        return super.getId();
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public List<Computer> getComputers() {
        return computers;
    }

    public void setComputers(List<Computer> computers) {
        this.computers = computers;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

    @Override
    public String toString() {
        return super.firstName + " " + super.lastName + " (" + level + ")";
    }
}
