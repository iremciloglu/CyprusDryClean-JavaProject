package dryclean.panels;

import dryclean.models.Employee;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/**
 * The {@code AddHealthInspection} class provides a GUI panel for adding health inspection
 * records for employees. It allows users to input the employee ID, inspection date,
 * and inspection notes.
 *
 * @author Irem Ciloglu
 * @version 3.0
 */
public class AddHealthInspection extends JPanel {

    private JTextField empIdField;
    private JTextField dateField;
    private JTextArea notesArea;
    private JButton submitButton;
    private JLabel resultLabel;
    private JLabel employeeIDLabel;
    private JLabel inspectionDateLabel;
    private JLabel notesLabel;
    private final SimpleDateFormat dateFormat;

    /**
     * Constructs the {@code AddHealthInspection} panel and initializes its components.
     *
     * @param parent The parent menu containing the employee data.
     */
    public AddHealthInspection(CyprusDryCleanMenu parent) {
        // Initialize date format
        dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateFormat.setLenient(false);
        createUIComponents();

        // Create input panel layout
        setLayout(new GridLayout(5, 2, 5, 5));

        // Add functionality to the submit button
        submitButton.addActionListener(e -> {
            try {
                int empId = Integer.parseInt(empIdField.getText().trim());
                String inspectionDateInput = dateField.getText().trim();
                String notes = notesArea.getText().trim();

                // Validate and parse the inspection date
                Date inspectionDate = dateFormat.parse(inspectionDateInput);

                // Perform health inspection addition
                String result = addHealthInspection(parent, empId, inspectionDate, notes);
                resultLabel.setText(result);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter a valid numeric Employee ID.");
            } catch (ParseException ex) {
                resultLabel.setText("Please enter the inspection date in the format dd/MM/yyyy.");
            }
        });
    }

    /**
     * Adds a health inspection for an employee.
     *
     * @param parent        The parent menu containing the employee list.
     * @param empId         Employee ID to identify the employee.
     * @param inspectionDate Date of the health inspection.
     * @param notes         Description of the health inspection.
     * @return A message indicating the result of the addition.
     */
    private String addHealthInspection(CyprusDryCleanMenu parent, int empId, Date inspectionDate, String notes) {
        ArrayList<Employee> employees = parent.employees;

        // Search for the employee
        for (Employee emp : employees) {
            if (emp.getId() == empId) {
                if (emp.getHealthInspection() == null) {
                    emp.setHealthInspection(new HashMap<>());
                }

                // Add health inspection to the employee
                emp.getHealthInspection().put(inspectionDate, notes);
                return "Health inspection added successfully.";
            }
        }

        return "Employee with ID " + empId + " does not exist.";
    }

    /**
     * Creates and arranges the UI components for the {@code AddHealthInspection} panel.
     */
    private void createUIComponents() {
        add(employeeIDLabel);
        add(empIdField);
        add(inspectionDateLabel);
        add(dateField);
        add(notesLabel);
        add(notesArea);
        add(new JLabel());
        add(submitButton);
        add(new JLabel());
        add(resultLabel);
    }
}
