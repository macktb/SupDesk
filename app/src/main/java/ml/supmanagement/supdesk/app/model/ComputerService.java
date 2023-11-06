package ml.supmanagement.supdesk.app.model;

import org.springframework.batch.core.*;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author Mack_TB
 * @since 15/09/2023
 * @version 1.0.0
 */

@Service
public class ComputerService {
    private final ComputerRepository computerRepository;
    private final StudentService studentService;
    private final EmployeeService employeeService;
    private final PaymentService paymentService;
    private final RentService rentService;
    @Autowired
    private JobLauncher jobLauncher;
    @Autowired
    private Job computerJob;

    @Autowired
    public ComputerService(ComputerRepository computerRepository, StudentService studentService, EmployeeService employeeService, PaymentService paymentService,/*, JobLauncher jobLauncher, Job job*/RentService rentService) {
        this.computerRepository = computerRepository;
        this.studentService = studentService;
        this.employeeService = employeeService;
        this.paymentService = paymentService;
        /*this.jobLauncher = jobLauncher;
        this.computerJob = job;*/
        this.rentService = rentService;
    }

    public Computer addComputer(String serialNumber, String mark, long price) {
        Computer computer = new Computer(serialNumber, mark, price);
        return computerRepository.save(computer);
    }

    public Computer addComputer(String serialNumber, String mark, long price, String description) {
        Computer computer = new Computer(serialNumber, mark, price, description);
        return computerRepository.save(computer);
    }


/*    public void addAllComputers(List<Computer> computers) {
        computerRepository.saveAll(computers);
    }*/

    public void addAllComputers(List<? extends Computer> computers) {
        computerRepository.saveAll(computers);
    }

    public Computer findComputerBySerialNumber(String serialNumber) {
        return computerRepository.findById(serialNumber).orElse(null);
    }

    public List<Computer> getAllComputers() {
        return computerRepository.findAll();
    }

    public long getNumberOfMachines() {
        return computerRepository.count();
    }

    public long getNumberOfSoldComputers() {
        return computerRepository.countByIsSold(true);
    }

    public long getNumberOfRentedComputers() {
        return computerRepository.countByIsRented(true);
    }

    public long getNumberOfUnassignedComputers() {
        return computerRepository.countByIsSoldAndIsRented(false, false);
    }

    public List<Computer> getUntakenComputers(String mark) {
        return computerRepository.findByMarkContainsIgnoreCaseAndIsSoldAndIsRented(mark, false, false);
    }

    public List<Computer> getComputerByStudent(Student student) {
        return computerRepository.findByUser(student);
    }

    public List<Computer> getUnrentedComputer() { //
        return computerRepository.findByIsRented(false);
    }

    public List<Computer> getUnrentedComputerStudent() { // student
        List<Computer> result = new ArrayList<>();
        List<Computer> unrentedComputers = computerRepository.findByIsRented(false);
        for (Computer computer : unrentedComputers) {
            if (computer.getUser() == null || computer.getUser() instanceof Student) {
                result.add(computer);
            }
        }
        return result;
    }

    public List<Computer> getUnsoldComputer() {
        return computerRepository.findByIsSold(false);
    }

    public boolean hasStudentPaidOldMachines(Student student) {
        long sum = 0;
        for (Computer computer : getComputerByStudent(student)) {
            for (Payment payment : paymentService.getPaymentByStudent(student)) {
                if (Objects.equals(payment.getComputer().getSerialNumber(), computer.getSerialNumber())) {
                    sum += payment.getAmount();
                }
            }
            if (sum < computer.getPrice()) {
                return false;
            }
            sum = 0;
        }
        return true;
    }

    public void updateComputer(String serialNumber, String newMark, long newPrice) {
        Computer storedCmputer = findComputerBySerialNumber(serialNumber);
        if (storedCmputer != null) {
            storedCmputer.setMark(newMark);
            storedCmputer.setPrice(newPrice);
            computerRepository.save(storedCmputer);
        } else {
            System.out.println("ERROR: update--------------");
        }
    }

    public void updateComputer(String serialNumber, String newMark, long newPrice, String newDescription) {
        Computer storedCmputer = findComputerBySerialNumber(serialNumber);
        if (storedCmputer != null) {
            storedCmputer.setMark(newMark);
            storedCmputer.setPrice(newPrice);
            storedCmputer.setDescription(newDescription);
            computerRepository.save(storedCmputer);
        } else {
            System.out.println("ERROR: update--------------");
        }
    }

    // sell a computer with fully payment
    public void updateComputer(String serialNumber, Long matricule) {
        Computer storedComputer = findComputerBySerialNumber(serialNumber);
        if (storedComputer != null) {
            Student student = studentService.findStudentByMatricule(matricule);
            storedComputer.setUser( student);
            storedComputer.setSold(true);
            Payment payment = paymentService.addPayment(storedComputer.getPrice(), student, storedComputer);
            computerRepository.save(storedComputer); // update
//            student.getComputers().add(storedComputer); // stock the computer to the list of student's computer
//            student.getPayments().add(payment);
        } else {
            System.out.println("ERROR: update--------------");
        }
    }

    // sell a computer with slice payment
    public void updateComputer(String serialNumber,Long matricule, PaymentPlan paymentPlan, int advance) {
        Computer storedComputer = findComputerBySerialNumber(serialNumber);
        if (storedComputer != null) {
            Student student = studentService.findStudentByMatricule(matricule);
            storedComputer.setUser( student);
            storedComputer.setSold(true);
            List<Payment> payments = paymentService.addAllPayments(student, storedComputer, paymentPlan, advance);
            computerRepository.save(storedComputer);
            /*student.getComputers().add(storedComputer);
            student.getPayments().addAll(payments);*/
        } else {
            System.out.println("ERROR: update-------------");
        }
    }

    // Rent a computer to an employee
    public void rentComputer(String serialNumber, Long matricule, LocalDate rentalStartDate) {
        Computer storedComputer = findComputerBySerialNumber(serialNumber);
        if (storedComputer != null) {
            Employee employee = employeeService.findEmployeeById(matricule);
            storedComputer.setUser( employee);
            storedComputer.setRented(true);
            Rent rent = rentService.addRent(rentalStartDate, employee, storedComputer);
            computerRepository.save(storedComputer); // update
//            employee.getComputers().add(storedComputer); // stock the computer to the list of student's computer
//            employee.getRents().add(rent);
        } else {
            System.out.println("ERROR: rent computer--------------");
        }
    }

    public void rentComputer(String serialNumber, Long matricule, LocalDate rentalStartDate, LocalDate rentalEndDate) {
        Computer storedComputer = findComputerBySerialNumber(serialNumber);
        if (storedComputer != null) {
            Employee employee = employeeService.findEmployeeById(matricule);
            if (rentalEndDate == null) {
                storedComputer.setUser( employee);
                storedComputer.setRented(true);
                Rent rent = rentService.addRent(rentalStartDate, employee, storedComputer);
            } else {
                Rent rent = rentService.addRent(rentalStartDate, rentalEndDate, employee, storedComputer);
            }
            computerRepository.save(storedComputer); // update
//            employee.getComputers().add(storedComputer); // stock the computer to the list of student's computer
//            employee.getRents().add(rent);
        } else {
            System.out.println("ERROR: rent computer--------------");
        }
    }

    public Rent endComputerRental(Long id) {
        Rent rent = rentService.endRental(id);
        Computer storedComputer = rent.getComputer();
        storedComputer.setUser(null);
        storedComputer.setRented(false);
        computerRepository.save(storedComputer);
        return rent;
    }

    public long getRentalCountByComputer(Computer computer) {
        return rentService.countByComputer(computer);
    }

    public BatchStatus runBatchJob(String filePath) {
        /*Map<String, JobParameter> params = new HashMap<>();
        params.put("time", new JobParameter(System.currentTimeMillis()));
        JobParameters jobParameters = new JobParameters(params);*/
        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addString("fullPathFileName", filePath)
                    .addLong("startAt", System.currentTimeMillis())
                    .toJobParameters();
//            JobLauncher jobLauncher = new SimpleJobLauncher();
            JobExecution jobExecution = jobLauncher.run(computerJob, jobParameters);
            while (jobExecution.isRunning()) {
                System.out.println("...........");
//                Platform.runLater(() -> AppUtil.getStockController().createAndPlayAnimation(AppUtil.getStockController().getProgressSpinImport()));
            }
            return jobExecution.getStatus();
        } catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException |
                 JobParametersInvalidException e) {
            throw new RuntimeException(e);
        }
    }
}
