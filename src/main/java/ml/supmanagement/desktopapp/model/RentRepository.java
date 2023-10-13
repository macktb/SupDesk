package ml.supmanagement.desktopapp.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Mack_TB
 * @since 13/10/2023
 * @version 1.0.0
 */

@Repository
public interface RentRepository extends JpaRepository<Rent, Long> {

}
