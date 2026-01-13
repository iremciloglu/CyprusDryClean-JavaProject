package dryclean.panels;

import dryclean.interfaces.CustomerManagement;
import dryclean.models.Customer;
import dryclean.models.Subscribed;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Date;

/**
 * The {@code AddSubscription} class provides a GUI panel for adding a subscription to a customer.
 * Users can enter a customer ID, and the panel will attempt to subscribe the corresponding customer.
 * @author Irem Ciloglu
 * @version 3.0
 */
public class AddSubscription extends JPanel {
    private JTextField cusIdField;
    private JLabel customerIDLabel;
    private JButton submitButton;
    private JLabel resultLabel;

    /**
     * Constructs the {@code AddSubscription} panel and initializes its components.
     *
     * @param parent The main menu containing the customer data.
     */
    public AddSubscription(CyprusDryCleanMenu parent) {
        setLayout(new GridLayout(3, 2, 10, 10)); // Layout for the panel
        createUIComponents();

        // Add functionality to the submit button
        submitButton.addActionListener(e -> {
            try {
                int customerId = Integer.parseInt(cusIdField.getText().trim());
                String result = addSubscription(parent, customerId);
                resultLabel.setText(result);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter a valid numeric Customer ID.");
            }
        });
    }

    /**
     * Adds a subscription for a customer.
     *
     * @param parent     The parent menu containing customer lists.
     * @param customerId The ID of the customer.
     * @return A message indicating the result of the subscription process.
     */
    private String addSubscription(CyprusDryCleanMenu parent, int customerId) {
        // Combine subscribed and unsubscribed customers
        ArrayList<Customer> allCustomers = new ArrayList<>();
        allCustomers.addAll(parent.subscribedCustomers);
        allCustomers.addAll(parent.unsubscribedCustomers);
        // Search for the customer
        for (Customer cus : allCustomers) {
            if (cus.getId() == customerId) {
                if (!cus.getSubscribed()) {
                    Subscribed newCus = new Subscribed(cus.getName(), cus.getSurname(), cus.getDateOfBirth(),
                            cus.getRegistrationDate(),new Date(), CustomerManagement.minDeposit);
                    newCus.setSubscribed(true); // Set the subscription to true
                    parent.unsubscribedCustomers.remove(cus);
                    parent.subscribedCustomers.add(newCus);
                    return "Customer subscribed successfully.";
                } else {
                    return "Customer is already subscribed.";
                }
            }
        }

        return "Customer with ID " + customerId + " does not exist.";
    }

    /**
     * Creates and arranges the UI components for the {@code AddSubscription} panel.
     */
    private void createUIComponents() {
        // Add components to the panel
        add(customerIDLabel);
        add(cusIdField);
        add(new JLabel());
        add(submitButton);
        add(new JLabel());
        add(resultLabel);
    }
}
