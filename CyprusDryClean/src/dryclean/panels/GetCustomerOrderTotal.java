package dryclean.panels;

import dryclean.models.*;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 * The {@code GetCustomerOrderTotal} class provides a graphical user interface (GUI)
 * for calculating and displaying the total cost of a customer's orders on a specified date.
 * @author Irem Ciloglu
 * @version 3.0
 */
public class GetCustomerOrderTotal extends JPanel {
    private JTextField cusIdField;
    private JTextField orderDateField;
    private JTextArea totalCostArea;
    private JLabel customerIDLabel;
    private JLabel orderDateLabel;
    private JLabel totalOrderCostLabel;
    private JButton submitButton;
    private final SimpleDateFormat dateFormat;

    /**
     * Constructor to initialize the {@code GetCustomerOrderTotal} panel.
     *
     * @param parent The main menu containing customer lists.
     */
    public GetCustomerOrderTotal(CyprusDryCleanMenu parent) {
        // Initialize date format
        dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateFormat.setLenient(false);
        createUIComponents();

        // Set layout for the panel
        setLayout(new GridLayout(4, 2, 5, 5));

        // Add functionality to the submit button
        submitButton.addActionListener(e -> {
            try {
                int customerId = Integer.parseInt(cusIdField.getText().trim());
                String orderDateInput = orderDateField.getText().trim();

                // Validate and parse the order date
                Date orderDate = dateFormat.parse(orderDateInput);

                // Calculate and display the total cost
                String result = calculateTotalCost(parent, customerId, orderDate);
                totalCostArea.setText(result);
            } catch (NumberFormatException ex) {
                totalCostArea.setText("Please enter a valid numeric Customer ID.");
            } catch (ParseException ex) {
                totalCostArea.setText("Please enter the order date in the format dd/MM/yyyy.");
            }
        });
    }

    /**
     * Calculates the total cost of a customer's orders on a specified date.
     *
     * @param parent     The main menu containing customer lists.
     * @param customerId The ID of the customer.
     * @param orderDate  The date of the orders to calculate.
     * @return A formatted string with the total cost or an error message.
     */
    private String calculateTotalCost(CyprusDryCleanMenu parent, int customerId, Date orderDate) {
        DecimalFormat df = new DecimalFormat("#.00");

        // Combine subscribed and unsubscribed customers
        ArrayList<Customer> allCustomers = new ArrayList<>();
        allCustomers.addAll(parent.subscribedCustomers);
        allCustomers.addAll(parent.unsubscribedCustomers);

        // Search for the customer
        for (Customer cus : allCustomers) {
            if (cus.getId() == customerId) {
                double totalCost = 0;
                for (Order order : cus.getOrders()) {
                    if (order.getOrderDate().compareTo(orderDate) == 0) {
                        totalCost += cus.calculateDiscount(order.totalOrderCost());
                    }
                }

                if (totalCost > 0) {
                    return "Total cost for orders on " + dateFormat.format(orderDate) + " is: " + df.format(totalCost) + " £.";
                } else {
                    return "No orders found for the given date.";
                }
            }
        }

        return "Customer with ID " + customerId + " does not exist.";
    }

    /**
     * Creates and adds UI components to the panel.
     */
    private void createUIComponents() {
        add(customerIDLabel);
        add(cusIdField);
        add(orderDateLabel);
        add(orderDateField);
        add(new JLabel());
        add(submitButton);
        add(new JLabel());
        add(totalCostArea);
    }
}
