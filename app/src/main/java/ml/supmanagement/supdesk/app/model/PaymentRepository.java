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
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByStudent(Student student);

    List<Payment> findByStudentAndComputer(Student student, Computer computer);
}
