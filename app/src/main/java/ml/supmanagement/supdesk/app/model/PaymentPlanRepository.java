package ml.supmanagement.supdesk.app.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author Mack_TB
 * @since 21/09/2023
 * @version 1.0.0
 */

@Repository
public interface PaymentPlanRepository extends JpaRepository<PaymentPlan, Long> {
    List<PaymentPlan> findByAmount(long amount);

    PaymentPlan findByAmountAndNumberOfMonths(long amount, int numberOfMonths);
}
