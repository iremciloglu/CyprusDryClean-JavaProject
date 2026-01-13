package dryclean.panels;

import dryclean.models.Customer;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * The {@code CompareTwoCustomersLiabilities} class provides a GUI panel for comparing
 * the liabilities (income generation) of two customers in the system.
 * Users can input two customer IDs to compare their total order incomes.
 *
 * @author Irem Ciloglu
 * @version 3.0
 */
public class CompareTwoCustomersLiabilities extends JPanel {
    private JTextField cus1IdField;
    private JTextField cus2IdField;
    private JButton compareButton;
    private JLabel secondCustomerIDLabel;
    private JLabel firstCustomerIDLabel;
    private JLabel resultLabel;

    /**
     * Constructs the {@code CompareTwoCustomersLiabilities} panel and initializes its components.
     *
     * @param parent The parent menu containing customer lists.
     */
    public CompareTwoCustomersLiabilities(CyprusDryCleanMenu parent) {
        setLayout(new GridLayout(4, 2, 5, 5)); // Layout for the panel
        createUIComponents();

        // Add functionality to the compare button
        compareButton.addActionListener(e -> {
            try {
                int customerId1 = Integer.parseInt(cus1IdField.getText().trim());
                int customerId2 = Integer.parseInt(cus2IdField.getText().trim());

                // Perform comparison and display result
                String result = compareCustomerLiability(parent, customerId1, customerId2);
                resultLabel.setText(result);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter valid numeric Customer IDs.");
            }
        });
    }

    /**
     * Compares the liabilities (income generation) of two customers.
     *
     * @param parent       The parent menu containing customer lists.
     * @param customerId1  ID of the first customer.
     * @param customerId2  ID of the second customer.
     * @return A message indicating the result of the comparison.
     */
    private String compareCustomerLiability(CyprusDryCleanMenu parent, int customerId1, int customerId2) {
        // Combine subscribed and unsubscribed customers
        ArrayList<Customer> allCustomers = new ArrayList<>();
        allCustomers.addAll(parent.subscribedCustomers);
        allCustomers.addAll(parent.unsubscribedCustomers);

        Customer cus1 = null, cus2 = null;

        // Find the customers by ID
        for (Customer cus : allCustomers) {
            if (cus.getId() == customerId1) {
                cus1 = cus;
            }
            if (cus.getId() == customerId2) {
                cus2 = cus;
            }
        }

        // Validate customer existence
        if (cus1 == null) {
            return "Customer with ID " + customerId1 + " does not exist.";
        }
        if (cus2 == null) {
            return "Customer with ID " + customerId2 + " does not exist.";
        }

        // Compare liabilities
        int result = cus1.compareTo(cus2);
        if (result > 0) {
            return "Customer with ID " + customerId1 + " brings " +
                    (cus1.calculateTotalOrderIncome() - cus2.calculateTotalOrderIncome()) + " £ more income.";
        } else if (result < 0) {
            return "Customer with ID " + customerId2 + " brings " +
                    (cus2.calculateTotalOrderIncome() - cus1.calculateTotalOrderIncome()) + " £ more income.";
        } else {
            return "Both customers bring the same income.";
        }
    }

    /**
     * Creates and arranges the UI components for the {@code CompareTwoCustomersLiabilities} panel.
     */
    private void createUIComponents() {
        add(firstCustomerIDLabel);
        add(cus1IdField);
        add(secondCustomerIDLabel);
        add(cus2IdField);
        add(new JLabel()); // Placeholder for spacing
        add(compareButton);
        add(resultLabel);
        add(new JLabel()); // Placeholder for spacing
    }
}
