package ml.supmanagement.supdesk.app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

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

    public Rent addRent(LocalDate rentalStartDate, Employee employee, Computer computer) {
        Rent rent = new Rent(rentalStartDate, employee, computer);
        return rentRepository.save(rent);
    }

    public Rent addRent(LocalDate rentalStartDate, LocalDate rentalEndDate, Employee employee, Computer computer) {
        Rent rent = new Rent(rentalStartDate, rentalEndDate, employee, computer);
        return rentRepository.save(rent);
    }

    public void addAllRents(List<Rent> rents) {
        rentRepository.saveAll(rents);
    }

    public Rent findRentById(Long id) {
        return rentRepository.findById(id).orElse(null);
    }

    public List<Rent> getAllRents() {
        return rentRepository.findAll();
    }

    public List<Rent> getRentByEmployee(Employee employee) {
        return rentRepository.findByEmployee(employee);
    }

    public List<Rent> getRentByComputer(Computer computer) {
        return rentRepository.findByComputer(computer);
    }

    public List<Rent> getRentByEmployeeAndComputer(Employee employee, Computer computer) {
        return rentRepository.findByEmployeeAndComputer(employee, computer);
    }

    public Rent updateRent(Long id, LocalDate rentalEndDate) {
        Rent storedRent = findRentById(id);
        if (storedRent != null) {
            storedRent.setRentalEndDate(rentalEndDate);
            return rentRepository.save(storedRent);
        } else {
            System.out.println("ERROR : update RENT--------------");
            return null;
        }
    }

    public Rent endRental(Long id) {
        Rent storedRent = findRentById(id);
        if (storedRent != null) {
            storedRent.setRentalEndDate(LocalDate.now());
            return rentRepository.save(storedRent);
        } else {
            System.out.println("ERROR : update RENT--------------");
            return null;
        }
    }

    public long countByComputer(Computer computer) {
        return rentRepository.countByComputer(computer);
    }
}
