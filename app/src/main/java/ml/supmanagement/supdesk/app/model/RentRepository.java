package ml.supmanagement.supdesk.app.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author Mack_TB
 * @since 13/10/2023
 * @version 1.0.0
 */

@Repository
public interface RentRepository extends JpaRepository<Rent, Long> {
    List<Rent> findByEmployee(Employee employee);
    List<Rent> findByComputer(Computer computer);

    List<Rent> findByEmployeeAndComputer(Employee employee, Computer computer);

    long countByComputer(Computer computer);
}
