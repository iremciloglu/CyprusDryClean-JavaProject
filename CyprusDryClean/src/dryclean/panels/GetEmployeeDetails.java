package dryclean.panels;

import dryclean.models.Employee;

import javax.swing.*;
import java.text.SimpleDateFormat;

/**
 * The {@code GetEmployeeDetails} class provides a GUI panel to retrieve and display details of an employee
 * based on their ID. It interacts with the main menu to fetch employee data.
 * @author Irem Ciloglu
 * @version 3.0
 */
public class GetEmployeeDetails extends JPanel {
    private JTextField empIdField;
    private JButton submitButton;
    private JTextArea empDetailsArea;
    private JLabel empIdLabel;

    /**
     * Constructs the {@code GetEmployeeDetails} panel and initializes its components.
     *
     * @param parent The main menu containing the list of employees.
     */
    public GetEmployeeDetails(CyprusDryCleanMenu parent) {
        createUIComponents();
        submitButton.addActionListener(e -> {
            try {
                int empId = Integer.parseInt(empIdField.getText().trim()); // Parse ID from text field
                String details = getDetails(parent, empId); // Fetch employee details
                empDetailsArea.setText(details); // Display details in text area
            } catch (NumberFormatException ex) {
                empDetailsArea.setText("Please enter a valid numeric Employee ID.");
            }
        });
    }

    /**
     * Initializes and adds UI components to the panel.
     */
    private void createUIComponents() {
        add(empIdLabel);
        add(empIdField);
        add(submitButton);
        add(empDetailsArea);
    }

    /**
     * Retrieves the details of an employee by ID.
     *
     * @param parent The main menu containing the list of employees.
     * @param empId  The ID of the employee to fetch details for.
     * @return A formatted string with the employee details or an error message.
     */
    private String getDetails(CyprusDryCleanMenu parent, int empId) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy"); // Define the date format

        for (Employee emp : parent.employees) {
            if (emp.getId() == empId) {
                // Use the Employee class's getDetails method to format the output
                StringBuilder details = new StringBuilder("Employee Details:\n");
                details.append("Name: ").append(emp.getName()).append("\n")
                        .append("Surname: ").append(emp.getSurname()).append("\n")
                        .append("Date of Birth: ").append(emp.getDateOfBirth() != null
                                ? dateFormat.format(emp.getDateOfBirth()) : "N/A").append("\n")
                        .append("Nationality: ").append(emp.getNationality() != null
                                ? emp.getNationality() : "N/A").append("\n")
                        .append("Start Date: ").append(emp.getStartDate() != null
                                ? dateFormat.format(emp.getStartDate()) : "N/A").append("\n")
                        .append("Work Permit End Date: ").append(emp.getWorkPermitEndDate() != null
                                ? dateFormat.format(emp.getWorkPermitEndDate()) : "N/A").append("\n")
                        .append("Health Inspections:\n");

                if (emp.getHealthInspection() != null && !emp.getHealthInspection().isEmpty()) {
                    emp.getHealthInspection().forEach((date, description) -> {
                        details.append("  - ").append(dateFormat.format(date)).append(": ").append(description).append("\n");
                    });
                } else {
                    details.append("No health inspections available.\n");
                }

                return details.toString();
            }
        }
        return "Employee with ID " + empId + " does not exist.";
    }
}
