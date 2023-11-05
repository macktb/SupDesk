package ml.supmanagement.supdesk.app.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author Mack_TB
 * @since 15/09/2023
 * @version 1.0.0
 */

@Repository
public interface ComputerRepository extends JpaRepository<Computer, String> {
    long countByIsSold(boolean isSold);
    long countByIsRented(boolean isRented);
    long countByIsSoldAndIsRented(boolean isSold, boolean isRented);
    Computer findBySerialNumber(String serialNumber); // <==> findById directly available in computerRepository
    List<Computer> findByMarkContainsIgnoreCaseAndIsSoldAndIsRented(String mark, boolean isSold, boolean isRented);
//    int updateComputerBySerialNumberAndStudentAndIsSoldTrue(String serialNumber, Student student);
    List<Computer> findByUser(User student);

    List<Computer> findByIsSold(boolean isSold);
    List<Computer> findByIsRented(boolean isRented);
}
