package ml.supmanagement.supdesk.app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Mack_TB
 * @since 11/10/2023
 * @version 1.0.0
 */

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee addEmployee(String firstName, String lastName, String username, String password, String function) {
        Employee employee = new Employee(firstName, lastName, username, password, function);
        return employeeRepository.save(employee);
    }

    public void addAllEmployees(List<Employee> employees) {
        employeeRepository.saveAll(employees);
    }

    public Employee findEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElse(null);
    }
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

}
