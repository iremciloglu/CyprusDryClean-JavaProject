package dryclean.panels;

import dryclean.models.Employee;

import javax.swing.*;

/**
 * The {@code DeleteEmployee} class provides a GUI panel for deleting employees by their ID.
 * Users can input an employee ID, and the system will search for and delete the employee
 * from the list of employees.
 * @author Irem Ciloglu
 * @version 3.0
 */
public class DeleteEmployee extends JPanel {
    private JPanel deleteEmpPanel;
    private JLabel empIdLabel;
    private JTextField empIdField;
    private JButton deleteButton;

    /**
     * Constructs the {@code DeleteEmployee} panel and initializes its components.
     *
     * @param parent The parent menu containing the list of employees.
     */
    public DeleteEmployee(CyprusDryCleanMenu parent) {
        createUIComponents();
        deleteButton.addActionListener(e -> deleteEmployee(parent));
    }

    /**
     * Deletes an employee by their ID.
     * If the employee exists, they are removed from the list, and a success message is displayed.
     * If the employee ID does not exist or is invalid, an appropriate error message is displayed.
     *
     * @param parent The parent menu containing the list of employees.
     */
    private void deleteEmployee(CyprusDryCleanMenu parent) {
        try {
            // Get the employee ID from the text field
            int empId = Integer.parseInt(empIdField.getText().trim());
            System.out.println(parent.employees.toString());
            int check = 0; // To check if the employee with the given ID exists
            for (Employee emp : parent.employees) {
                if (emp.getId() == empId) {
                    check = 1;
                    parent.employees.remove(emp);
                    JOptionPane.showMessageDialog(this, "Employee is deleted.", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    empIdField.setText(""); // Clear the input field
                    break;
                }
            }

            if (check == 0) {
                JOptionPane.showMessageDialog(this, "Employee with ID " + empId + " does not exist.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                empIdField.setText(""); // Clear the input field
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric ID.",
                    "Input Error", JOptionPane.WARNING_MESSAGE);
            empIdField.setText(""); // Clear the input field
        }
    }

    /**
     * Creates and arranges the UI components for the {@code DeleteEmployee} panel.
     */
    private void createUIComponents() {
        add(empIdLabel);
        add(empIdField);
        add(deleteButton);
    }
}
