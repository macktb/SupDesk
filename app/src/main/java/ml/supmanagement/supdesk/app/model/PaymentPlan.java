package ml.supmanagement.supdesk.app.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

/**
 * @author Mack_TB
 * @since 21/09/2023
 * @version 1.0.0
 */

@Entity
public class PaymentPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name; // as 3-Month Plan
    private int numberOfMonths;
    private long monthlyAmount;
    private long amount;

    public PaymentPlan() {

    }

    public PaymentPlan(int numberOfMonths, long amount) {
        this.name = "Forfait " + numberOfMonths + " mois";
        this.numberOfMonths = numberOfMonths;
        this.monthlyAmount = amount / numberOfMonths; // 300000 / 10 = 30000
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumberOfMonths() {
        return numberOfMonths;
    }

    public void setNumberOfMonths(int numberOfMonths) {
        this.numberOfMonths = numberOfMonths;
    }

    public long getMonthlyAmount() {
        return monthlyAmount;
    }

    public void setMonthlyAmount(long monthlyAmount) {
        this.monthlyAmount = monthlyAmount;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return name + " : " + amount;
    }
}
