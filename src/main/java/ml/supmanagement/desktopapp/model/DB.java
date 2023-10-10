package ml.supmanagement.desktopapp.model;

import ml.supmanagement.desktopapp.model.Computer;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */

public class DB {
//    private String JDBC_DRIVER = "org.h2.Driver";
//    private String DB_URL = "jdbc:h2:./src/main/resources/db/demosup";
    private final String JDBC_DRIVER = "com.mysql.jdbc.Driver";
    private final String DB_URL = "jdbc:mysql://localhost:3306/demosup";
    private static DB instance;
    private static Connection connection;

    private DB() {
        createConnection();
    }

    public static DB getInstance() {
        if (instance == null) {
            instance = new DB();
        }
        return instance;
    }

    private void createConnection() {
        try {
            Class.forName(JDBC_DRIVER); // Register JDBC driver
            System.out.println("Connection to database...");
            connection = DriverManager.getConnection(DB_URL, "root", ""); // Open a connection
            connection.setAutoCommit(true);

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Le réseau MYSQL(TCP/IP) n'est pas demarré !");
            e.printStackTrace();
        }
    }

    public static void closeConnection() {
        try {
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        instance = null;
        System.out.println("MYSQL Database is closed !");
    }

    public void createStudent(String firstName, String lastName, String birthDay,
                              String sex, String level) {
        String insertSQL = "INSERT INTO student (first_name, last_name, birthday)" +
                "VALUES(?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {
            preparedStatement.setString(1, firstName);
            preparedStatement.setString(2, lastName);
            preparedStatement.setString(3, birthDay);
            preparedStatement.setString(4, sex);
            preparedStatement.setString(5, level);
            preparedStatement.executeUpdate();
            System.out.println("The student was created");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Student getStudent(long id) {
        String query = "SELECT * FROM student WHERE id = '" + id + "'";
        Student student = null;
        try (
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query)
        ) {
            if (resultSet.next()) {
                String firstName = resultSet.getString(2);
                String lastName = resultSet.getString(3);
                LocalDate birthday = resultSet.getObject(4, LocalDate.class);
                String level = resultSet.getString(6);
                student = new Student(id, firstName, lastName, birthday, level);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return student;
    }

    public List<Student> getStudents() {
        String query = "SELECT * FROM student";
        List<Student> students = new ArrayList<>();
        try (
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query)
        ) {
            while (resultSet.next()) {
                long id = resultSet.getLong(1);
                String firstName = resultSet.getString(2);
                String lastName = resultSet.getString(3);
                LocalDate birthday = resultSet.getObject(4, LocalDate.class);
                Student student = new Student(id, firstName, lastName, birthday);
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public void updateStudent(long id, String firstName, String lastName, String birthDay,
                              String sex, String level) {
        String query = "UPDATE student" +
                    "SET first_name= '" +firstName+ "', last_name= '" +lastName+ "', birthday= '" +birthDay+ "', sex = '" + sex + "'"+
                    "WHERE id = " + id;
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)){
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(long id) {
        String query = "DELETE FROM student " +
                        "WHERE id = '" + id + "'";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)){
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int execUpdate(String query) {
        try {
            Statement statement = connection.createStatement();
            int exec = statement.executeUpdate(query);
            return exec;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void createComputer(String serialNumber, String mark, double price) {
        String insertSQL = "INSERT INTO computer (serial_number, mark, price)" +
                            "VALUES(?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {
            preparedStatement.setString(1, serialNumber);
            preparedStatement.setString(2, mark);
            preparedStatement.setDouble(3, price);
            /*if (student != null) {
                preparedStatement.setLong(4, student.getMatricule());
            } else {
                preparedStatement.setLong(4, 0);
            }*/
            preparedStatement.executeUpdate();
            System.out.println("The computer was created");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int updateComputer(String serialNumber, int student_id) {
        String query = "UPDATE computer SET student_id= '"+student_id+"', isSold = 'true' WHERE serial_number= '"+serialNumber+"'";
        return execUpdate(query);
    }

    public int updateComputer(String oldSerialNumber, String newSerialNumber) {
        String query = "UPDATE computer SET serial_number= '"+newSerialNumber+"' WHERE serial_number= '"+oldSerialNumber+"'";
        return execUpdate(query);
    }

    public int updateComputer(String serialNumber, String mark, double price, long student_id) {
        String query = "UPDATE computer SET mark= '"+mark+"', price= '"+price+"', student_id= '"+student_id+"' WHERE serial_number= '"+serialNumber+"'";
        return execUpdate(query);
    }

    public Computer getComputer(String serialNumber) {
        String query = "SELECT * FROM computer " +
                        "WHERE serial_number = '" + serialNumber + "'";
        Computer computer = null;
        try (
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query)
        ) {
            if (resultSet.next()) {
                String mark = resultSet.getString(2);
                long price = resultSet.getLong(3);
                Student student = getStudent(resultSet.getLong(4));
                computer = new Computer(serialNumber, mark, price, student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return computer;
    }

    public Computer getComputer(long studentID) {
        String query = "SELECT * FROM computer " +
                "WHERE student_id = '" + studentID + "'";
        Computer computer = null;
        try (
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query)
        ) {
            if (resultSet.next()) {
                String serialNumber = resultSet.getString(1);
                String mark = resultSet.getString(2);
                long price = resultSet.getLong(3);
                Student student = getStudent(resultSet.getLong(4));
                computer = new Computer(serialNumber, mark, price, student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return computer;
    }

    public int counter(String query) {
        int count = 0;
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            if (resultSet.next()) {
                count = resultSet.getInt("count");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }

    public int numberOfMachines() {
        String query = "SELECT COUNT(*) AS count FROM computer";
        return counter(query);
    }

    public int numberOfMachinesSold() {
        String query = "SELECT COUNT(*) AS count FROM computer WHERE isSold = 'true'";
        return counter(query);
    }

    public int numberOfMachinesNotSold() {
        String query = "SELECT COUNT(*) AS count FROM computer WHERE isSold = 'false'";
        return counter(query);
    }

    public List<Computer> getComputers() {
        String query = "SELECT * FROM computer";
        List<Computer> computers = new ArrayList<>();
        try (
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query)
        ) {
            while (resultSet.next()) {
                String serialNumber = resultSet.getString(1);
                String mark = resultSet.getString(2);
                long price = resultSet.getLong(3);
                Student student = getStudent(resultSet.getLong(4));
                Computer computer = new Computer(serialNumber, mark, price, student);
                computers.add(computer);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return computers;
    }

    public List<Computer> getComputers(String mark) {
        String query = "SELECT * FROM computer " +
                        "WHERE mark LIKE '%" + mark + "%' AND isSold = 'false' AND isRented = 'false'";
        List<Computer> computers = new ArrayList<>();
        try (
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query)
        ) {
            while (resultSet.next()) {
                String serialNumber = resultSet.getString(1);
                String markFullName = resultSet.getString(2);
                long price = resultSet.getLong(3);
//                Student student = getStudent(resultSet.getLong(4));
                Computer computer = new Computer(serialNumber, markFullName, price);
                computers.add(computer);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return computers;
    }
}
