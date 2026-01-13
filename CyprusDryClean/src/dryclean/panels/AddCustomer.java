package dryclean.panels;

import dryclean.models.*;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

/**
 * The {@code AddCustomer} class provides a GUI panel for adding new customers
 * (both subscribed and unsubscribed) to the system. It collects customer details
 * such as name, surname, date of birth, subscription status, and deposit details.
 * @author Irem Ciloglu
 * @version 3.0
 */
public class AddCustomer extends JPanel {

    private JPanel addCustomerPanel;
    private JTextField nameField;
    private JTextField surnameField;
    private JCheckBox depositCheckBox;
    private JTextField depositField;
    private JButton submitButton;
    private JLabel nameLabel;
    private JLabel surnameLabel;
    private JLabel subscribeLabel;
    private JLabel depositLabel;
    private JLabel depositEnterLabel;
    private JLabel dobLabel;
    private JTextField dobField;
    private JComboBox subscriptionComboBox;
    private final SimpleDateFormat dateFormat;

    /**
     * Constructs the {@code AddCustomer} panel and initializes its components.
     *
     * @param parent The parent frame containing customer data.
     */
    public AddCustomer(CyprusDryCleanMenu parent) {
        setLayout(new GridLayout(8, 2, 10, 10)); // Grid layout for better organization
        createUIComponents();

        // Initialize date format
        dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateFormat.setLenient(false);

        // Add action listeners
        depositCheckBox.addActionListener(e -> depositField.setEnabled(depositCheckBox.isSelected()));
        submitButton.addActionListener(e -> saveCustomer(parent));
    }

    /**
     * Saves the customer information entered in the form and adds it to the respective list
     * (subscribed or unsubscribed) in the parent menu.
     *
     * @param parent The parent frame containing customer data.
     */
    private void saveCustomer(CyprusDryCleanMenu parent) {
        String name = nameField.getText().trim();
        String surname = surnameField.getText().trim();
        String dobText = dobField.getText().trim();
        boolean isSubscribed = Objects.equals(subscriptionComboBox.getSelectedItem(), "Yes");
        boolean isDepositChecked = depositCheckBox.isSelected();

        // Validate input fields
        if (isValidName(name) || isValidName(surname)) {
            JOptionPane.showMessageDialog(this, "Please enter valid Name and Surname (letters only).",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Date dob;
        try {
            dob = dateFormat.parse(dobText);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Date of Birth in dd/MM/yyyy format.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Date currentDate = new Date(); // Current registration date
        if (isSubscribed) {
            Subscribed newCustomer = new Subscribed(name, surname, dob, currentDate, currentDate);
            newCustomer.setSubscribed(true);

            if (isDepositChecked) {
                try {
                    double deposit = Double.parseDouble(depositField.getText().trim());
                    if (deposit < newCustomer.minDeposit) {
                        JOptionPane.showMessageDialog(this, "Deposit must be at least " +
                                newCustomer.minDeposit, "Input Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    newCustomer.setDepositPaid(deposit);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid deposit amount.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            parent.subscribedCustomers.add(newCustomer); // Add customer to subscribed list
            JOptionPane.showMessageDialog(this, "Subscribed Customer added successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            Unsubscribed newCustomer = new Unsubscribed(name, surname, dob, currentDate);
            parent.unsubscribedCustomers.add(newCustomer); // Add customer to unsubscribed list
            JOptionPane.showMessageDialog(this, "Unsubscribed Customer added successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        }

        // Clear fields after successful addition
        nameField.setText("");
        surnameField.setText("");
        dobField.setText("");
        subscriptionComboBox.setSelectedIndex(0);
        depositCheckBox.setSelected(false);
        depositField.setText("");
        depositField.setEnabled(false);
    }

    /**
     * Initializes and arranges the UI components for the {@code AddCustomer} panel.
     */
    private void createUIComponents() {
        add(nameLabel);
        add(nameField);
        add(surnameLabel);
        add(surnameField);
        add(dobLabel);
        add(dobField);
        add(subscribeLabel);
        add(subscriptionComboBox);
        add(depositLabel);
        add(depositCheckBox);
        add(depositEnterLabel);
        add(depositField);
        add(new JLabel()); // Placeholder for spacing
        add(submitButton);
    }

    /**
     * Validates if the given input is a valid name (letters and spaces only).
     *
     * @param input The input string to validate.
     * @return {@code true} if the input is valid, {@code false} otherwise.
     */
    private boolean isValidName(String input) {
        return input == null || input.isEmpty() || !input.matches("[A-Za-z\\s-]+");
    }
}
