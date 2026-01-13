package dryclean.panels;

import dryclean.models.*;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.Random;

/**
 * The {@code AddOrder} class provides a GUI panel for adding orders to the system.
 * Users can specify customer ID, order date, payment status, and multiple laundry items.
 * The panel validates user input and assigns random employees to each laundry item.
 *
 * @author Irem Ciloglu
 * @version 3.0
 */
public class AddOrder extends JPanel {

    private JPanel AddOrderPanel;
    private JTextField dateField;
    private JCheckBox paidCheckBox;
    private JTextField cusIdField;
    private JLabel orderDateLabel;
    private JLabel paidLabel;
    private JLabel cusIdLabel;
    private JTextField laundryCountField;
    private JTextField typeField;
    private JTextField quantityField;
    private JTextField notesField;
    private JTextField priceField;
    private JButton submitOrderButton;
    private JButton submitItemButton;
    private JLabel howManyLaundryItemLabel;
    private JLabel typeLabel;
    private JLabel quantityLabel;
    private JLabel priceLabel;
    private JLabel notesLabel;
    private JLabel drycleanLabel;
    private JComboBox dryCleanComboBox;
    private final SimpleDateFormat dateFormat;
    private Order newOrder;
    private int remainingItems;

    /**
     * Constructs the {@code AddOrder} panel and initializes its components.
     *
     * @param parent The main menu containing the customer and employee data.
     */
    public AddOrder(CyprusDryCleanMenu parent) {

        dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateFormat.setLenient(false);
        createUIComponents();

        // Create and initialize components
        setLayout(new GridLayout(11, 2, 5, 5));

        // Add functionality to the Start Order button
        submitOrderButton.addActionListener(e -> {
            try {
                int customerId = Integer.parseInt(cusIdField.getText().trim());
                String orderDate = dateField.getText().trim();
                boolean isPaid = paidCheckBox.isSelected();
                int itemCount = Integer.parseInt(laundryCountField.getText().trim());

                // Validate date
                Date parsedOrderDate = dateFormat.parse(orderDate);

                // Find customer
                Customer customer = findCustomerById(parent, customerId);
                if (customer == null) {
                    JOptionPane.showMessageDialog(this, "Customer with ID " + customerId + " does not exist.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Initialize a new order
                newOrder = new Order();
                newOrder.setOrderDate(parsedOrderDate);
                newOrder.setIsPaid(isPaid);
                remainingItems = itemCount;

                submitItemButton.setEnabled(true);
                typeField.setEnabled(true);
                quantityField.setEnabled(true);
                priceField.setEnabled(true);
                notesField.setEnabled(true);
                dryCleanComboBox.setEnabled(true);
                JOptionPane.showMessageDialog(this, "Order started for Customer ID " + customerId +
                        ". Add laundry items.", "Success", JOptionPane.INFORMATION_MESSAGE);
                customer.putOrder(newOrder);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric values for Customer ID and Number of Laundry Items.",
                        "Error", JOptionPane.INFORMATION_MESSAGE);

            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid order date in dd/MM/yyyy format.",
                        "Error", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Add functionality to the Add Laundry Item button
        submitItemButton.addActionListener(e -> {
            if (remainingItems <= 0) {
                JOptionPane.showMessageDialog(this, "All items for this order have already been added.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                submitItemButton.setEnabled(false);
                return;
            }

            try {
                String type = typeField.getText().trim();
                int quantity = Integer.parseInt(quantityField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim());
                String notes = notesField.getText().trim();
                boolean isDry = Objects.equals(dryCleanComboBox.getSelectedItem(), "Yes");

                // Validate input
                if (type.isEmpty() || quantity <= 0 || price <= 0 || notes.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please ensure all laundry item fields are filled out correctly.",
                            "Error", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                // Create laundry item
                LaundryItem newItem;
                if (isDry) {
                    newItem = new DryClean(type, quantity, price, notes);
                } else {
                    newItem = new WetClean(type, quantity, price, notes);
                }

                // Assign a random employee to the laundry item
                assignRandomEmployee(parent, newItem);

                // Add laundry item to the order
                newOrder.addLaundryItem(newItem);
                remainingItems--;
                JOptionPane.showMessageDialog(this, "Laundry item added. Remaining items to add: " +
                        remainingItems, "Success", JOptionPane.INFORMATION_MESSAGE);

                if (remainingItems == 0) {
                    submitItemButton.setEnabled(false);
                    JOptionPane.showMessageDialog(this, "All items added. Order completed.",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric values for Quantity and Price.",
                        "Error", JOptionPane.INFORMATION_MESSAGE);
            }

            typeField.setText("");
            quantityField.setText("");
            priceField.setText("");
            notesField.setText("");
        });

        cusIdField.setText("");
        laundryCountField.setText("");
        dateField.setText("");
    }

    /**
     * Finds a customer by ID from both subscribed and unsubscribed lists.
     *
     * @param parent     The main menu containing customer lists.
     * @param customerId The ID of the customer to find.
     * @return The customer if found, otherwise null.
     */
    private Customer findCustomerById(CyprusDryCleanMenu parent, int customerId) {
        for (Customer customer : parent.subscribedCustomers) {
            if (customer.getId() == customerId) {
                return customer;
            }
        }
        for (Customer customer : parent.unsubscribedCustomers) {
            if (customer.getId() == customerId) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Assigns a random employee to a laundry item.
     *
     * @param parent The main menu containing employee list.
     * @param item   The laundry item to assign.
     */
    private void assignRandomEmployee(CyprusDryCleanMenu parent, LaundryItem item) {
        Random rand = new Random();
        if (!parent.employees.isEmpty()) {
            Employee assignedEmployee = parent.employees.get(rand.nextInt(parent.employees.size()));
            item.setAssignedEmployee(assignedEmployee);
        }
    }

    /**
     * Creates and arranges the UI components for the {@code AddOrder} panel.
     */
    private void createUIComponents() {
        // Add components to the panel
        add(cusIdLabel);
        add(cusIdField);
        add(orderDateLabel);
        add(dateField);
        add(paidLabel);
        add(paidCheckBox);
        add(howManyLaundryItemLabel);
        add(laundryCountField);
        add(new JLabel());
        add(submitOrderButton);
        add(typeLabel);
        add(typeField);
        add(quantityLabel);
        add(quantityField);
        add(priceLabel);
        add(priceField);
        add(notesLabel);
        add(notesField);
        add(drycleanLabel);
        add(dryCleanComboBox);
        add(new JLabel());
        add(submitItemButton);
    }
}
