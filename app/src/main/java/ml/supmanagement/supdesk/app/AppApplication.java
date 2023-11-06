package ml.supmanagement.supdesk.app;

import javafx.application.Application;
import ml.supmanagement.supdesk.app.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.List;

/**
 * @author Mack_TB
 * @since 06/09/2023
 * @version 1.0.0
 */

@SpringBootApplication
public class AppApplication implements CommandLineRunner {
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private StudentService studentService;
    @Autowired
    private ComputerService computerService;
    @Autowired
    private PaymentPlanService paymentPlanService;


    public static void main(String[] args) {
//		SpringApplication.run(DesktopAppApplication.class, args);
        Application.launch(MainApp.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        fictitiousData();
    }

    private void fictitiousData() {
        Employee employee1 = new Employee("Oumar", "DIARRA", "oumar.diarra", "123456", "Logisticien");
        Employee employee2 = new Employee("Bakary", "KONTAO", "bakary.kontao", "654321", "Chargé de portefeuille");
        Employee employee3 = new Employee("Aîcha", "COULIBALY", "aicha.coulibaly", "123456", "Hotesse d'accueil");
        employeeService.addAllEmployees(List.of(employee1, employee2, employee3));

        studentService.addStudent("Awa", "Traoré", LocalDate.of(2000, 5, 15), 'F', "L1");
        studentService.addStudent("Moussa", "Camara", LocalDate.of(2001, 7, 22), 'H', "L2");
        studentService.addStudent("Mariam", "Diarra", LocalDate.of(1999, 3, 10), 'F', "L3");
        studentService.addStudent("Ibrahim", "Toure", LocalDate.of(2000, 8, 5), 'H', "L2");
        Student student5 = new Student("Aïssatou", "Koné", LocalDate.of(2002, 2, 20), 'F', "L1");
        Student student6 = new Student("Amadou", "Sow", LocalDate.of(1998, 12, 18), 'H', "M1");
        Student student7 = new Student("Kadiatou", "Coulibaly", LocalDate.of(2001, 1, 8), 'F', "L3");
        Student student8 = new Student("Modibo", "Diabaté", LocalDate.of(1999, 9, 30), 'H', "L2");
        Student student9 = new Student("Aminata", "Konaté", LocalDate.of(2003, 4, 14), 'F', "L1");
        Student student10 = new Student("Samba", "Doumbia", LocalDate.of(2002, 11, 25), 'H', "M1");
        studentService.addAllStudents(List.of(student5, student6, student7, student8, student9, student10));

        Computer computer1 = new Computer("SN001", "HP", 300000, "RAM: 8 GB ; HDD: 1T; Processeur: i5 ");
        Computer computer2 = new Computer("SN002", "HP", 300000, "RAM: 8 GB ; HDD: 1T; Processeur: i5 ");
        Computer computer3 = new Computer("SN003", "HP", 300000, "RAM: 8 GB ; HDD: 1T; Processeur: i5 ");
        Computer computer4 = new Computer("SN004", "HP", 300000, "RAM: 8 GB ; HDD: 1T; Processeur: i5 ");
        Computer computer5 = new Computer("SN005", "HP", 300000, "RAM: 8 GB ; HDD: 1T; Processeur: i5 ");
        Computer computer6 = new Computer("SN006", "Asus", 400000, "RAM: 8 GB ; HDD: 1T; Processeur: i7 ");
        Computer computer7 = new Computer("SN007", "Asus", 400000, "RAM: 8 GB ; HDD: 1T; Processeur: i7 ");
        Computer computer8 = new Computer("SN008", "Samsung", 200000, "RAM: 4 GB ; HDD: 1T; Processeur: i3 ");
        Computer computer9 = new Computer("SN009", "Toshiba", 275000, "RAM: 4 GB ; HDD: 1T; Processeur: i5 ");
        Computer computer10 = new Computer("SN010", "Toshiba", 275000, "RAM: 4 GB ; HDD: 1T; Processeur: i5 ");

        computerService.addAllComputers(List.of(computer1, computer2, computer3, computer4, computer5, computer6, computer7, computer8, computer9, computer10));
//		computerService.addComputer("SN006", "Asus", 400000, "RAM: 8 GB ; HDD: 1T; Processeur: i");
//		computerService.addAllComputers(List.of(computer5, computer6));

        PaymentPlan paymentPlan1 = new PaymentPlan(5, 200000);
        PaymentPlan paymentPlan2 = new PaymentPlan(4, 200000);
        PaymentPlan paymentPlan3 = new PaymentPlan(10, 300000);
        PaymentPlan paymentPlan4 = new PaymentPlan(6, 300000);
        paymentPlanService.addAllPaymentPlans(List.of(paymentPlan1, paymentPlan2, paymentPlan3, paymentPlan4));
    }
}
