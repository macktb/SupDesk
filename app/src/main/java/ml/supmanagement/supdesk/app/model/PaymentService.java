package ml.supmanagement.supdesk.app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author Mack_TB
 * @since 21/09/2023
 * @version 1.0.0
 */

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
//    private final ComputerService computerService;

    @Autowired
    public PaymentService(PaymentRepository paymentRepository/*, ComputerService computerService*/) {
        this.paymentRepository = paymentRepository;
//        this.computerService = computerService;
    }

    /*public Payment addPayment(Student student, Computer computer, PaymentPlan paymentPlan) {
        Payment payment = new Payment(student, computer, paymentPlan);
        return paymentRepository.save(payment);
    }*/

    public Payment addPayment(long amount, Student student, Computer computer) { // fully payment
        Payment payment = new Payment(amount, student, computer);
        return paymentRepository.save(payment);
    }

    public void addAllPayments(List<Payment> payments) {
        paymentRepository.saveAll(payments);
    }

    public List<Payment> addAllPayments(Student student, Computer computer, PaymentPlan paymentPlan) { // without advance
        List<Payment> payments = new ArrayList<>();
        for (int i = 0; i < paymentPlan.getNumberOfMonths(); i++) {
            Payment payment = new Payment(student, computer, paymentPlan);
            payment.setDueDate(LocalDate.now().plusMonths(i));
            payments.add(payment);
        }
        return paymentRepository.saveAll(payments);
    }

    public List<Payment> addAllPayments(Student student, Computer computer, PaymentPlan paymentPlan, int advance) { // with advance
        List<Payment> payments = new ArrayList<>();
        for (int i = 0; i < paymentPlan.getNumberOfMonths(); i++) {
            Payment payment = new Payment(student, computer, paymentPlan);
            payment.setDueDate(LocalDate.now().plusMonths(i));
            if (i < advance) {
                payment.setAmount(paymentPlan.getMonthlyAmount());
                payment.setPaymentDate(LocalDate.now());
            }
            payments.add(payment);
        }
        return paymentRepository.saveAll(payments);
    }

    public Payment findPaymentById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public List<Payment> getPaymentByStudent(Student student) {
        return paymentRepository.findByStudent(student);
    }

    public List<Payment> getPaymentByStudentAndComputer(Student student, Computer computer) {
        return paymentRepository.findByStudentAndComputer(student, computer);
    }
    public Long getPaidAmountByStudentByComputer(Student student, Computer computer) {
        Long sum = null;
        if (student != null) {
           sum = 0L;
           for (Payment payment : getPaymentByStudent(student)) {
               if (Objects.equals(payment.getComputer().getSerialNumber(), computer.getSerialNumber())) {
                   sum += payment.getAmount();
               }
           }
        }
        return sum;
    }


    public Payment updatePayment(Long id) {
        Payment storedPayment = findPaymentById(id);
        if (storedPayment != null) {
            storedPayment.setAmount(storedPayment.getPaymentPlan().getMonthlyAmount());
            return paymentRepository.save(storedPayment);
        } else {
            System.out.println("ERROR : update --------------");
            return null;
        }
    }

    public void updatePayment(Long id, long amount) {
        Payment storedPayment = findPaymentById(id);
        if (storedPayment != null) {
            storedPayment.setAmount(amount);
            paymentRepository.save(storedPayment);
        } else {
            System.out.println("ERROR : update --------------");
        }
    }
}
