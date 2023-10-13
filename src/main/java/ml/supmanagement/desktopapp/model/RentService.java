package ml.supmanagement.desktopapp.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * @author Mack_TB
 * @since 13/10/2023
 * @version 1.0.0
 */

@Service
public class RentService {
    private final RentRepository rentRepository;

    @Autowired
    public RentService(RentRepository rentRepository) {
        this.rentRepository = rentRepository;
    }

    public Rent addRent(LocalDateTime rentalStartDate, Employee employee, Computer computer) {
        Rent rent = new Rent(rentalStartDate, employee, computer);
        return rentRepository.save(rent);
    }

    
}
