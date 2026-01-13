package dryclean.panels;

import dryclean.models.Customer;

import javax.swing.*;

/**
 * The {@code DeleteCustomer} class provides a GUI panel for deleting customers by their ID.
 * Users can input a customer ID, and the system will search for and delete the customer
 * from either the subscribed or unsubscribed customer lists.
 * @author Irem Ciloglu
 * @version 3.0
 */
public class DeleteCustomer extends JPanel {
    private JTextField cusIdField;
    private JButton deleteButton;
    private JLabel cusIdLabel;
    private JPanel deleteCustomerPanel;

    /**
     * Constructs the {@code DeleteCustomer} panel and initializes its components.
     *
     * @param parent The main menu containing customer lists.
     */
    public DeleteCustomer(CyprusDryCleanMenu parent) {
        createUIComponents();
        deleteButton.addActionListener(e -> deleteCustomer(parent));
    }

    /**
     * Creates and arranges the UI components for the {@code DeleteCustomer} panel.
     */
    private void createUIComponents() {
        cusIdField = new JTextField(15);
        add(cusIdLabel);
        add(cusIdField);
        add(deleteButton);
    }

    /**
     * Deletes a customer by ID and provides feedback.
     *
     * @param parent The main menu containing the list of customers.
     */
    private void deleteCustomer(CyprusDryCleanMenu parent) {
        try {
            // Parse the customer ID from the input field
            int customerId = Integer.parseInt(cusIdField.getText().trim());

            // Debugging statement to print employee list (can be removed in production)
            System.out.println(parent.employees.toString());

            // Search and delete the customer from subscribed customers
            for (Customer cus : parent.subscribedCustomers) {
                if (cus.getId() == customerId) {
                    parent.subscribedCustomers.remove(cus);
                    JOptionPane.showMessageDialog(this,
                            "Subscribed Customer with ID " + customerId + " has been successfully deleted.",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }

            // Search and delete the customer from unsubscribed customers
            for (Customer cus : parent.unsubscribedCustomers) {
                if (cus.getId() == customerId) {
                    parent.unsubscribedCustomers.remove(cus);
                    JOptionPane.showMessageDialog(this,
                            "Unsubscribed Customer with ID " + customerId + " has been successfully deleted.",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }

            // If customer ID is not found in either list
            JOptionPane.showMessageDialog(this,
                    "Customer with ID " + customerId + " does not exist.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            // Handle invalid number input
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid numeric Customer ID.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            // Catch-all for any unexpected exceptions
            JOptionPane.showMessageDialog(this,
                    "An unexpected error occurred: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace(); // Log the exception for debugging purposes
        }
    }
}
