package ml.supmanagement.supdesk.app.model;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Mack_TB
 * @since 11/10/2023
 * @version 1.0.0
 */

public interface UserRepository<T extends User> extends JpaRepository<T, Long> {

}
