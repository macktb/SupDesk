package ml.supmanagement.supdesk.app.model;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * @author Mack_TB
 * @since 21/09/2023
 * @version 1.0.0
 */

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private long amount;
    private LocalDate dueDate;
    private LocalDate paymentDate;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
    @ManyToOne
    @JoinColumn(name = "computer_id")
    private Computer computer;
    @ManyToOne
    @JoinColumn(name = "payment_plan_id")
    private PaymentPlan paymentPlan;

    public Payment() {

    }

    public Payment(Student student, Computer computer, PaymentPlan paymentPlan) { // for payment in slices
//        this.amount = paymentPlan.getMonthlyAmount(); // will be give later when updating payment
//        this.dueDate = LocalDate.now();
        this.student = student;
        this.computer = computer;
        this.paymentPlan = paymentPlan;
    }

    public Payment(long amount, Student student, Computer computer) { // for fully payment
        this.amount = amount;
        this.dueDate = LocalDate.now();
        this.paymentDate = LocalDate.now();
        this.student = student;
        this.computer = computer;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Computer getComputer() {
        return computer;
    }

    public void setComputer(Computer computer) {
        this.computer = computer;
    }

    public PaymentPlan getPaymentPlan() {
        return paymentPlan;
    }

    public void setPaymentPlan(PaymentPlan paymentPlan) {
        this.paymentPlan = paymentPlan;
    }

    @Override
    public String toString() {
        if (amount == 0) {
            if (dueDate.getMonth().toString().length() == 3) {
                return dueDate.getMonth().toString() + "\t\t\t\t\t" + dueDate;
            }
            if (dueDate.getMonth().toString().length() <= 5) {
                return dueDate.getMonth().toString() + "\t\t\t\t" + dueDate;
            }
            return dueDate.getMonth().toString() + "\t\t\t" + dueDate;
        } else {
            return dueDate.getMonth().toString() + "\t" + amount;
        }
    }
}
