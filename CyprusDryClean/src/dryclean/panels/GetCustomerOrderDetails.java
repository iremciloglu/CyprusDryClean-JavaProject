package dryclean.panels;

import dryclean.models.*;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 * The {@code GetCustomerOrderDetails} class provides a graphical user interface (GUI)
 * to fetch and display the details of a customer's orders on a specific date.
 * @author Irem Ciloglu
 * @version 3.0
 */
public class GetCustomerOrderDetails extends JPanel {
    private JTextField cusIdField;
    private JTextField orderDateField;
    private JButton submitButton;
    private JTextArea orderDetailsArea;
    private JLabel customerIDLabel;
    private JLabel orderDateLabel;
    private JScrollPane areaScrollPane;
    private final SimpleDateFormat dateFormat;

    /**
     * Constructor that initializes the {@code GetCustomerOrderDetails} panel and its components.
     *
     * @param parent The parent menu containing customer lists.
     */
    public GetCustomerOrderDetails(CyprusDryCleanMenu parent) {
        createUIComponents();

        // Initialize date format
        dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateFormat.setLenient(false);
        setLayout(new GridLayout(4, 2, 5, 1));

        // Add functionality to the submit button
        submitButton.addActionListener(e -> {
            try {
                int customerId = Integer.parseInt(cusIdField.getText().trim());
                String orderDateInput = orderDateField.getText().trim();

                // Validate and parse the order date
                Date orderDate = dateFormat.parse(orderDateInput);

                // Fetch and display order details
                String details = fetchOrderDetails(parent, customerId, orderDate);
                orderDetailsArea.setText(details);
            } catch (NumberFormatException ex) {
                orderDetailsArea.setText("Please enter a valid numeric Customer ID.");
            } catch (ParseException ex) {
                orderDetailsArea.setText("Please enter the order date in the format dd/MM/yyyy.");
            }
        });
    }

    /**
     * Fetches order details for a specific customer and order date.
     *
     * @param parent     The parent menu containing customer lists.
     * @param customerId The ID of the customer.
     * @param orderDate  The date of the order to fetch.
     * @return A formatted string containing the order details or an error message.
     */
    private String fetchOrderDetails(CyprusDryCleanMenu parent, int customerId, Date orderDate) {
        // Combine subscribed and unsubscribed customers
        ArrayList<Customer> allCustomers = new ArrayList<>();
        allCustomers.addAll(parent.subscribedCustomers);
        allCustomers.addAll(parent.unsubscribedCustomers);

        // Search for the customer
        for (Customer cus : allCustomers) {
            if (cus.getId() == customerId) {
                ArrayList<Order> wantedOrders = new ArrayList<>();
                for (Order order : cus.getOrders()) {
                    if (order.getOrderDate().compareTo(orderDate) == 0) {
                        wantedOrders.add(order);
                    }
                }

                if (wantedOrders.isEmpty()) {
                    return "No orders found for the given date.";
                }

                // Format and display orders
                StringBuilder details = new StringBuilder();
                details.append("Orders on ").append(dateFormat.format(orderDate)).append(":\n\n");
                for (Order order : wantedOrders) {
                    details.append(order.toString()).append("\n");
                }
                return details.toString();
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
        add(new JLabel(""));
        add(submitButton);
        add(new JLabel(""));
        areaScrollPane = new JScrollPane(orderDetailsArea);
        add(areaScrollPane);
    }
}
