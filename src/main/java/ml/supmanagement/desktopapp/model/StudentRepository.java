package ml.supmanagement.desktopapp.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Mack_TB
 * @since 15/09/2023
 * @version 1.0.1
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
