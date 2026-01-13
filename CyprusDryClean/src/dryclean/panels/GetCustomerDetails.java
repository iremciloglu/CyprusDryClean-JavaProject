package dryclean.panels;

import dryclean.models.Customer;

import javax.swing.*;

/**
 * The {@code GetCustomerDetails} class provides a graphical user interface (GUI) panel
 * for fetching and displaying the details of a specific customer based on their ID.
 * @author Irem Ciloglu
 * @version 3.0
 */
public class GetCustomerDetails extends JPanel {

    private JTextField cusIdField;
    private JButton submitButton;
    private JTextArea cusDetailsArea;
    private JLabel cusIdLabel;
    private JPanel getCustomerDetailsPanel;

    /**
     * Constructor that initializes the {@code GetCustomerDetails} panel and its components.
     *
     * @param parent The parent menu containing the list of customers.
     */
    public GetCustomerDetails(CyprusDryCleanMenu parent) {
        createUIComponents();

        // Add functionality to the submit button
        submitButton.addActionListener(e -> {
            try {
                int cusId = Integer.parseInt(cusIdField.getText().trim()); // Parse ID from text field
                String details = getDetails(parent, cusId); // Fetch customer details
                cusDetailsArea.setText(details); // Display details in the text area
            } catch (NumberFormatException ex) {
                cusDetailsArea.setText("Please enter a valid numeric Customer ID.");
            }
        });
    }

    /**
     * Fetches customer details based on the provided ID.
     *
     * @param parent     The main menu containing the list of customers.
     * @param customerId The ID of the customer to fetch details for.
     * @return A formatted string with the customer details or an error message if the customer is not found.
     */
    private String getDetails(CyprusDryCleanMenu parent, int customerId) {
        for (Customer cus : parent.subscribedCustomers) {
            if (cus.getId() == customerId) {
                return formatCustomerDetails(cus);
            }
        }
        for (Customer cus : parent.unsubscribedCustomers) {
            if (cus.getId() == customerId) {
                return formatCustomerDetails(cus);
            }
        }
        return "Customer with ID " + customerId + " does not exist.";
    }

    /**
     * Formats customer details into a readable string.
     *
     * @param customer The customer whose details need to be formatted.
     * @return A formatted string with the customer's details.
     */
    private String formatCustomerDetails(Customer customer) {
        StringBuilder details = new StringBuilder();
        details.append("Customer Details:\n")
                .append("Name: ").append(customer.getName()).append("\n")
                .append("Surname: ").append(customer.getSurname()).append("\n")
                .append("Total Orders Count: ").append(customer.getOrders().size()).append("\n")
                .append("Registration Date: ").append(customer.getRegistrationDate()).append("\n");

        if (customer instanceof dryclean.models.Subscribed) {
            details.append("Subscription Date: ").append(((dryclean.models.Subscribed) customer).getSubscriptionDate()).append("\n")
                    .append("Deposit Paid: ").append(((dryclean.models.Subscribed) customer).getDepositPaid());
        }

        return details.toString();
    }

    /**
     * Creates and adds UI components to the panel.
     */
    private void createUIComponents() {
        add(cusIdLabel);
        add(cusIdField);
        add(submitButton);
        add(cusDetailsArea);
    }
}
