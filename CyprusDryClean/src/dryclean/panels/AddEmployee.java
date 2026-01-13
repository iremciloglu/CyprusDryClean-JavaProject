package dryclean.panels;

import dryclean.models.Employee;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * The {@code AddEmployee} class provides a GUI panel for adding new employees
 * to the system. It collects employee details such as name, surname, nationality,
 * date of birth, start date, and work permit end date.
 * @author Irem Ciloglu
 * @version 3.0
 */
public class AddEmployee extends JPanel {

    private final SimpleDateFormat dateFormat;
    private JTextField nameField;
    private JTextField surnameField;
    private JTextField nationalityField;
    private JTextField dobField;
    private JTextField startDateField;
    private JTextField workPermitEndDateField;
    private JButton saveButton;
    private JLabel nameLabel;
    private JPanel addEmployeePanel;
    private JLabel nationalityLabel;
    private JLabel dobLabel;
    private JLabel startDateLabel;
    private JLabel workPermitEndDateLabel;
    private JLabel surnameLabel;

    /**
     * Constructs the {@code AddEmployee} panel and initializes its components.
     *
     * @param parent The parent frame containing employee data.
     */
    public AddEmployee(CyprusDryCleanMenu parent) {
        setLayout(new GridLayout(8, 2, 10, 10)); // Grid layout with 8 rows, 2 columns

        // Initialize date format
        dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateFormat.setLenient(false);

        createUIComponents();

        // Save Button Action Listener
        saveButton.addActionListener(e -> saveEmployee(parent));
    }

    /**
     * Creates and arranges the UI components for the {@code AddEmployee} panel.
     */
    private void createUIComponents() {
        // Add components to the panel
        add(nameLabel);
        add(nameField);
        add(surnameLabel);
        add(surnameField);
        add(nationalityLabel);
        add(nationalityField);
        add(dobLabel);
        add(dobField);
        add(startDateLabel);
        add(startDateField);
        add(workPermitEndDateLabel);
        add(workPermitEndDateField);
        add(saveButton);
    }

    /**
     * Saves the employee information entered in the form and adds it to the
     * employee list in the parent menu.
     *
     * @param parent The parent frame containing employee data.
     */
    private void saveEmployee(CyprusDryCleanMenu parent) {
        // Retrieve and validate input
        String name = nameField.getText().trim();
        String surname = surnameField.getText().trim();
        String nationality = nationalityField.getText().trim();
        String dob = dobField.getText().trim();
        String startDate = startDateField.getText().trim();
        String workPermitEndDate = workPermitEndDateField.getText().trim();

        if (isValidName(name)) {
            JOptionPane.showMessageDialog(this, "Invalid name format. Please enter letters only.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (isValidName(surname)) {
            JOptionPane.showMessageDialog(this, "Invalid surname format. Please enter letters only.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (isValidName(nationality)) {
            JOptionPane.showMessageDialog(this, "Invalid nationality format. Please enter letters only.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Clear fields after validation
        nameField.setText("");
        surnameField.setText("");
        nationalityField.setText("");
        startDateField.setText("");
        workPermitEndDateField.setText("");
        dobField.setText("");

        try {
            Employee newEmployee = new Employee(
                    name,
                    surname,
                    nationality,
                    dateFormat.parse(dob),
                    dateFormat.parse(startDate),
                    dateFormat.parse(workPermitEndDate)
            );
            parent.employees.add(newEmployee); // Add the new employee to the list
            System.out.println("Employee added successfully: " + newEmployee.toString());
            JOptionPane.showMessageDialog(this, "Employee added successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Please use dd/MM/yyyy.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Validates if the given input is a valid name (letters and spaces only).
     *
     * @param input The input string to validate.
     * @return {@code true} if the input is invalid, {@code false} otherwise.
     */

    private boolean isValidName(String input) {
        return input == null || input.isEmpty() || !input.matches("[A-Za-z\\s-]+");
    }
}
