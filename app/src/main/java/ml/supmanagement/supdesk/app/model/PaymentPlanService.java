package ml.supmanagement.supdesk.app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Mack_TB
 * @since 21/09/2023
 * @version 1.0.0
 */

@Service
public class PaymentPlanService {
    private final PaymentPlanRepository paymentPlanRepository;

    @Autowired
    public PaymentPlanService(PaymentPlanRepository paymentPlanRepository) {
        this.paymentPlanRepository = paymentPlanRepository;
    }

    public PaymentPlan addPaymentPlan(int numberOfMonths, long amount) {
        PaymentPlan paymentPlan = new PaymentPlan(numberOfMonths, amount);
        if (amount % numberOfMonths == 0) {
            return paymentPlanRepository.save(paymentPlan);
        } else {
            System.out.println("PaymentPlan invalide:"+amount+" n'est pas divisible à "+numberOfMonths);
            return null;
        }
    }

    public void addAllPaymentPlans(List<PaymentPlan> paymentPlans) {
        for (PaymentPlan pp : paymentPlans) {
            addPaymentPlan(pp.getNumberOfMonths(), pp.getAmount());
        }
//        paymentPlanRepository.saveAll(paymentPlans);
    }

    public PaymentPlan findPaymentPlanById(Long id) {
        return paymentPlanRepository.findById(id).orElse(null);
    }

    public List<PaymentPlan> findPaymentPlanByAmount(long amount) {
        return paymentPlanRepository.findByAmount(amount);
    }

    public PaymentPlan findPaymentPlanByAmountAndNumberOfMonths(long amount, int numberOfMonths) {
        return paymentPlanRepository.findByAmountAndNumberOfMonths(amount, numberOfMonths);
    }

    public List<PaymentPlan> getAllPaymentPlans() {
        return paymentPlanRepository.findAll();
    }

    public boolean isPaymentPlanValid(int numberOfMonths, long amount) {
//        PaymentPlan paymentPlan = new PaymentPlan(numberOfMonths, amount);
        if (amount % numberOfMonths == 0) {
            return true;
        } else {
            System.out.println("PaymentPlan invalide:"+amount+" n'est pas divisible à "+numberOfMonths);
            return false;
        }
    }
}
