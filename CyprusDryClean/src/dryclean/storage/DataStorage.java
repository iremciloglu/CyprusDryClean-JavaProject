package dryclean.storage;

import java.sql.*;
import java.util.ArrayList;
import dryclean.models.*;

/**
 * The {@code DataStorage} class provides methods for connecting to the database
 * and performing CRUD operations for employees and customers in the Cyprus Dry Clean system.
 * It uses JDBC to interact with a MySQL database.
 * @author Irem Ciloglu
 * @version 4.0
 */
public class DataStorage {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/CyprusDryCleanDB";
    private static final String USER = "cng443user";
    private static final String PASSWORD = "1234";

    /**
     * Establishes a connection to the database.
     *
     * @return A {@code Connection} object to the database.
     * @throws SQLException If a database access error occurs.
     */
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASSWORD);
    }

    /**
     * Loads all employees from the database.
     *
     * @return An {@code ArrayList} of {@code Employee} objects containing all employees.
     */
    public static ArrayList<Employee> loadEmployees() {
        ArrayList<Employee> employees = new ArrayList<>();
        String query = "SELECT * FROM Employee";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Employee employee = new Employee(resultSet.getString("name"),
                        resultSet.getString("surname"), resultSet.getString("nationality"),
                        resultSet.getDate("dateOfBirth"), resultSet.getDate("startDate"),
                        resultSet.getDate("workPermitEndDate")
                );
                employees.add(employee);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employees;
    }

    /**
     * Loads all customers (both subscribed and unsubscribed) from the database.
     *
     * @return An {@code ArrayList} of {@code Customer} objects containing all customers.
     */
    public static ArrayList<Customer> loadCustomers() {
        ArrayList<Customer> customers = new ArrayList<>();
        String query = "SELECT * FROM Customer";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String type = resultSet.getString("type");
                if ("s".equals(type)) {
                    Subscribed customer = new Subscribed(resultSet.getString("name"),
                            resultSet.getString("surname"), resultSet.getDate("dateOfBirth"),
                            resultSet.getDate("registrationDate"),
                            resultSet.getDate("subscriptionDate"), resultSet.getDouble("depositPaid"));
                    customer.setSubscribed(true);
                    customers.add(customer);
                } else if ("u".equals(type)) {
                    Unsubscribed customer = new Unsubscribed(resultSet.getString("name"),
                            resultSet.getString("surname"), resultSet.getDate("dateOfBirth"),
                            resultSet.getDate("registrationDate"));
                    customer.setSubscribed(false);
                    customers.add(customer);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customers;
    }

    /**
     * Saves all employees to the database. This method first deletes all existing
     * records in the `Employee` table and then inserts all the provided employees.
     *
     * <p>Note: This approach is suitable for small projects or scenarios where
     * data consistency can be reset completely.</p>
     *
     * @param employees A {@link ArrayList} of {@link Employee} objects to be saved.
     */
    public static void saveEmployees(ArrayList<Employee> employees) {
        String deleteQuery = "DELETE FROM Employee";
        String insertQuery = "INSERT INTO Employee (employeeID, name, surname, nationality, dateOfBirth, startDate, workPermitEndDate) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = connect()) {
            // Step 1: Delete all records
            try (PreparedStatement deleteStatement = connection.prepareStatement(deleteQuery)) {
                deleteStatement.executeUpdate();
            }

            // Step 2: Re-insert all employees
            try (PreparedStatement insertStatement = connection.prepareStatement(insertQuery)) {
                for (Employee employee : employees) {
                    insertStatement.setInt(1, employee.getId());
                    insertStatement.setString(2, employee.getName());
                    insertStatement.setString(3, employee.getSurname());
                    insertStatement.setString(4, employee.getNationality());
                    insertStatement.setDate(5, new java.sql.Date(employee.getDateOfBirth().getTime()));
                    insertStatement.setDate(6, new java.sql.Date(employee.getStartDate().getTime()));
                    insertStatement.setDate(7, new java.sql.Date(employee.getWorkPermitEndDate().getTime()));
                    insertStatement.addBatch();
                }
                insertStatement.executeBatch(); // Execute batch insertion
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Deletes all customers from the database and then saves a new customer.
     *
     * This method first clears the `Customer` table and then inserts a new customer record.
     *
     * @param customers The list of {@code Customer} objects to be saved.
     */
    public static void saveCustomers(ArrayList<Customer> customers) {
        String deleteQuery = "DELETE FROM Customer";
        String insertQuery = "INSERT INTO Customer (customerID, name, surname, dateOfBirth, registrationDate, type, subscriptionDate, depositPaid) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = connect();
             PreparedStatement deleteStatement = connection.prepareStatement(deleteQuery);
             PreparedStatement insertStatement = connection.prepareStatement(insertQuery)) {

            // Step 1: Delete all existing customers
            deleteStatement.executeUpdate();

            // Step 2: Insert new customers
            for (Customer customer : customers) {
                insertStatement.setInt(1, customer.getId());
                insertStatement.setString(2, customer.getName());
                insertStatement.setString(3, customer.getSurname());
                insertStatement.setDate(4, new java.sql.Date(customer.getDateOfBirth().getTime()));
                insertStatement.setDate(5, new java.sql.Date(customer.getRegistrationDate().getTime()));
                insertStatement.setString(6, customer instanceof Subscribed ? "s" : "u");

                if (customer instanceof Subscribed) {
                    Subscribed subscribedCustomer = (Subscribed) customer;
                    insertStatement.setDate(7, new java.sql.Date(subscribedCustomer.getSubscriptionDate().getTime()));
                    insertStatement.setDouble(8, subscribedCustomer.getDepositPaid());
                } else {
                    insertStatement.setDate(7, new Date(0)); // No subscription date for unsubscribed customers
                    insertStatement.setDouble(8, 0);  // No deposit for unsubscribed customers
                }

                insertStatement.addBatch(); // Add to batch for efficiency
            }

            insertStatement.executeBatch(); // Execute all inserts in a batch for performance
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
