package dryclean.panels;

import javax.swing.*;
import java.awt.*;

/**
 * The {@code MainPanel} class represents the main menu panel in the CyprusDryClean Management System.
 * It provides buttons to navigate to various functionalities such as managing employees, customers, orders,
 * and subscriptions.
 *
 * @author Irem Ciloglu
 * @version 3.0
 */
public class MainPanel extends JPanel {
    private JButton addEmployeeButton;
    private JButton deleteEmployeeButton;
    private JButton listAllEmployeesButton;
    private JButton listEmployeeDetailsButton;
    private JButton compareTwoCustomersLiabilitiesButton;
    private JButton addCustomerButton;
    private JButton addHealthInspectionButton;
    private JButton addSubscriptionButton;
    private JButton getCustomerOrderTotalButton;
    private JButton getCustomerOrderDetailsButton;
    private JButton addOrderButton;
    private JButton listAllCustomersButton;
    private JButton getCustomerDetailsButton;
    private JButton deleteCustomerButton;
    private JPanel MainPanel;

    /**
     * Constructs the {@code MainPanel} and initializes its components.
     *
     * @param parent The main menu containing the panel switching logic.
     */
    public MainPanel(CyprusDryCleanMenu parent) {
        setLayout(new GridLayout(7, 2, 10, 10)); // 7 rows, 2 columns, 10px spacing
        createUIComponents(); // Initialize components

        // Add action listeners to buttons
        addEmployeeButton.addActionListener(e -> parent.switchPanel("AddEmployee"));
        deleteEmployeeButton.addActionListener(e -> parent.switchPanel("DeleteEmployee"));
        listAllEmployeesButton.addActionListener(e -> parent.switchPanel("ListEmployees"));
        listEmployeeDetailsButton.addActionListener(e -> parent.switchPanel("GetEmployeeDetails"));
        compareTwoCustomersLiabilitiesButton.addActionListener(e -> parent.switchPanel("CompareTwoCustomersLiabilities"));
        addCustomerButton.addActionListener(e -> parent.switchPanel("AddCustomer"));
        addHealthInspectionButton.addActionListener(e -> parent.switchPanel("AddHealthInspection"));
        addSubscriptionButton.addActionListener(e -> parent.switchPanel("AddSubscription"));
        getCustomerOrderTotalButton.addActionListener(e -> parent.switchPanel("GetCustomerOrderTotal"));
        getCustomerOrderDetailsButton.addActionListener(e -> parent.switchPanel("GetCustomerOrderDetails"));
        addOrderButton.addActionListener(e -> parent.switchPanel("AddOrder"));
        listAllCustomersButton.addActionListener(e -> parent.switchPanel("ListCustomers"));
        getCustomerDetailsButton.addActionListener(e -> parent.switchPanel("GetCustomerDetails"));
        deleteCustomerButton.addActionListener(e -> parent.switchPanel("DeleteCustomer"));
    }

    /**
     * Initializes and adds the UI components (buttons) to the panel.
     */
    private void createUIComponents() {
        // Initialize buttons
        addEmployeeButton = new JButton("Add Employee");
        deleteEmployeeButton = new JButton("Delete Employee");
        listAllEmployeesButton = new JButton("List All Employees");
        listEmployeeDetailsButton = new JButton("List Employee Details");
        compareTwoCustomersLiabilitiesButton = new JButton("Compare Two Customers' Liabilities");
        addCustomerButton = new JButton("Add Customer");
        addHealthInspectionButton = new JButton("Add Health Inspection");
        addSubscriptionButton = new JButton("Add Subscription");
        getCustomerOrderTotalButton = new JButton("Get Customer Order Total");
        getCustomerOrderDetailsButton = new JButton("Get Customer Order Details");
        addOrderButton = new JButton("Add Order");
        listAllCustomersButton = new JButton("List All Customers");
        getCustomerDetailsButton = new JButton("Get Customer Details");
        deleteCustomerButton = new JButton("Delete Customer");

        // Add buttons to the panel
        add(addEmployeeButton);
        add(deleteEmployeeButton);
        add(listAllEmployeesButton);
        add(listEmployeeDetailsButton);
        add(compareTwoCustomersLiabilitiesButton);
        add(addCustomerButton);
        add(addHealthInspectionButton);
        add(addSubscriptionButton);
        add(getCustomerOrderTotalButton);
        add(getCustomerOrderDetailsButton);
        add(addOrderButton);
        add(listAllCustomersButton);
        add(getCustomerDetailsButton);
        add(deleteCustomerButton);
    }
}
