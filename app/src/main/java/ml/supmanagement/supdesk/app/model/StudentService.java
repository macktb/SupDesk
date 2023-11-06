package ml.supmanagement.supdesk.app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * @author Mack_TB
 * @since 15/09/2023
 * @version 1.0.1
 */

@Service
public class StudentService {
    private final StudentRepository studentRepository;
//    private final PaymentRepository paymentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, LocalDate birthday, char sex, String level) {
        Student student = new Student(firstName, lastName, birthday, sex, level);
        return studentRepository.save(student);
    }

    public void addAllStudents(List<Student> students) {
        studentRepository.saveAll(students);
    }

    public Student findStudentByMatricule(Long matricule) {
        return studentRepository.findById(matricule)
                                .orElse(null);
    }
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /*public List<Payment> getPaymentByStudentId(Long matricule) {

    }*/
}
