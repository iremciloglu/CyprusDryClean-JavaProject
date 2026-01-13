package dryclean.panels;

import dryclean.models.*;
import dryclean.security.IntegrityCheckThread;
import dryclean.storage.DataStorage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/**
 * The {@code CyprusDryCleanMenu} class is the main JFrame of the CyprusDryClean management system.
 * It acts as the central hub for managing customer, employee, and order operations via a GUI.
 * The application supports functionalities like adding, deleting, and listing customers and employees,
 * as well as managing orders and subscriptions.
 * @author Irem Ciloglu
 * @version 4.0
 */
public class CyprusDryCleanMenu extends JFrame {
    //IntegrityCheckThread thread = new IntegrityCheckThread().start();

    private JPanel mainPanel; // Main container panel
    private JMenuBar menuBar;

    public ArrayList<Employee> employees;
    public ArrayList<Customer> customers;
    public ArrayList<Subscribed> subscribedCustomers;
    public ArrayList<Unsubscribed> unsubscribedCustomers;
    private final CardLayout cardLayout; // Layout manager to switch between panels

    /**
     * Constructs the main menu of the CyprusDryClean application.
     * Initializes the GUI components, loads data from files, and sets up the menu structure.
     */
    public CyprusDryCleanMenu() {
        // Start the thread for security
        new IntegrityCheckThread(customers).start();

        // Load data or initialize empty lists
        this.customers = DataStorage.loadCustomers();
        this.employees = DataStorage.loadEmployees();
        this.subscribedCustomers = new ArrayList<>();
        this.unsubscribedCustomers = new ArrayList<>();
        for( Customer customer : customers){
            if (customer.getSubscribed()){
                subscribedCustomers.add((Subscribed) customer);
            }
            else
                unsubscribedCustomers.add((Unsubscribed) customer);
        }

        // JFrame properties
        setTitle("CyprusDryClean Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // Initialize CardLayout
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add main menu panel
        MainPanel mainMenuPanel = new MainPanel(this);
        mainPanel.add(mainMenuPanel, "MainMenu");
        menuBar = createMenuBar();
        setJMenuBar(menuBar);

        // Add a WindowListener to handle the close event
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int choice = JOptionPane.showConfirmDialog(
                        CyprusDryCleanMenu.this,
                        "Are you sure you want to exit?",
                        "Confirm Exit", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

                if (choice == JOptionPane.YES_OPTION) {
                    saveAllData();
                    new IntegrityCheckThread(customers).saveDataAndHash(); // Save data and hash
                    System.exit(0); // Exit the application
                }
            }
        });

        // Add other panels
        mainPanel.add(new AddEmployee(this), "AddEmployee");
        mainPanel.add(new ListEmployees(this), "ListEmployees");
        mainPanel.add(new DeleteEmployee(this), "DeleteEmployee");
        mainPanel.add(new GetEmployeeDetails(this), "GetEmployeeDetails");
        mainPanel.add(new AddCustomer(this), "AddCustomer");
        mainPanel.add(new DeleteCustomer(this), "DeleteCustomer");
        mainPanel.add(new GetCustomerDetails(this), "GetCustomerDetails");
        mainPanel.add(new ListCustomers(this), "ListCustomers");
        mainPanel.add(new AddOrder(this), "AddOrder");
        mainPanel.add(new GetCustomerOrderDetails(this), "GetCustomerOrderDetails");
        mainPanel.add(new GetCustomerOrderTotal(this), "GetCustomerOrderTotal");
        mainPanel.add(new AddSubscription(this), "AddSubscription");
        mainPanel.add(new CompareTwoCustomersLiabilities(this), "CompareTwoCustomersLiabilities");
        mainPanel.add(new AddHealthInspection(this), "AddHealthInspection");

        // Add mainPanel to JFrame
        add(mainPanel);

        // Show the main menu panel
        cardLayout.show(mainPanel, "MainMenu");
    }

    /**
     * Saves all customer and employee data to their respective files.
     */
    public void saveAllData() {
        customers.clear();
        customers.addAll(unsubscribedCustomers);
        customers.addAll(subscribedCustomers);
        DataStorage.saveEmployees(employees);
        DataStorage.saveCustomers(customers);
    }

    /**
     * Switches the current panel displayed in the main container to the specified panel.
     * If the panel being switched to require refreshing, such as {@code ListCustomers} or {@code ListEmployees},
     * their respective {@code refreshPanel} methods are called to update the panel with the latest data.
     *
     * @param panelName The name of the panel to display. Valid values include "ListCustomers" and "ListEmployees".
     */
    public void switchPanel(String panelName) {
        for (Component comp : mainPanel.getComponents()) {
            if (comp instanceof ListCustomers && panelName.equals("ListCustomers")) {
                ((ListCustomers) comp).refreshPanel(this);
            }
            else if(comp instanceof ListEmployees && panelName.equals("ListEmployees")){
                ((ListEmployees) comp).refreshPanel(this);
            }
        }
        cardLayout.show(mainPanel, panelName);
    }

    /**
     * Creates the menu bar with customer, employee, order, and other operations menus.
     *
     * @return The constructed {@code JMenuBar}.
     */
    private JMenuBar createMenuBar() {
        JMenuBar jMenuBar = new JMenuBar();

        JMenu cusMenu = new JMenu("Customer Operations");
        JMenu empMenu = new JMenu("Employee Operations");
        JMenu orderMenu = new JMenu("Order Operations");
        JMenu otherMenu = new JMenu("Other Operations");

        JMenuItem cusItem1 = new JMenuItem("Add Customer");
        JMenuItem cusItem2 = new JMenuItem("Delete Customer");
        JMenuItem cusItem3 = new JMenuItem("Get Customer Details");
        JMenuItem cusItem4 = new JMenuItem("List Customers");
        JMenuItem cusItem5 = new JMenuItem("Add Subscription");
        JMenuItem cusItem6 = new JMenuItem("Compare two Customers Liabilities");

        JMenuItem empItem1 = new JMenuItem("Add Employee");
        JMenuItem empItem2 = new JMenuItem("Delete Employee");
        JMenuItem empItem3 = new JMenuItem("Get Employee Details");
        JMenuItem empItem4 = new JMenuItem("List Employees");
        JMenuItem empItem5 = new JMenuItem("Add Health Inspection");

        JMenuItem orderItem1 = new JMenuItem("Add Order");
        JMenuItem orderItem2 = new JMenuItem("Get Order Total Cost");
        JMenuItem orderItem3 = new JMenuItem("Get Order Details");

        JMenuItem otherItem1 = new JMenuItem("Main Page");
        JMenuItem otherItem2 = new JMenuItem("Exit");

        cusMenu.add(cusItem1);
        cusMenu.add(cusItem2);
        cusMenu.add(cusItem3);
        cusMenu.add(cusItem4);
        cusMenu.add(cusItem5);
        cusMenu.add(cusItem6);

        empMenu.add(empItem1);
        empMenu.add(empItem2);
        empMenu.add(empItem3);
        empMenu.add(empItem4);
        empMenu.add(empItem5);

        orderMenu.add(orderItem1);
        orderMenu.add(orderItem2);
        orderMenu.add(orderItem3);

        otherMenu.add(otherItem1);
        otherMenu.add(otherItem2);

        jMenuBar.add(cusMenu);
        jMenuBar.add(empMenu);
        jMenuBar.add(orderMenu);
        jMenuBar.add(otherMenu);

        // Add action listeners to menu items
        cusItem1.addActionListener(e -> switchPanel("AddCustomer"));
        cusItem2.addActionListener(e -> switchPanel("DeleteCustomer"));
        cusItem3.addActionListener(e -> switchPanel("GetCustomerDetails"));
        cusItem4.addActionListener(e -> switchPanel("ListCustomers"));
        cusItem5.addActionListener(e -> switchPanel("AddSubscription"));
        cusItem6.addActionListener(e -> switchPanel("CompareTwoCustomersLiabilities"));
        empItem1.addActionListener(e -> switchPanel("AddEmployee"));
        empItem2.addActionListener(e -> switchPanel("DeleteEmployee"));
        empItem3.addActionListener(e -> switchPanel("GetEmployeeDetails"));
        empItem4.addActionListener(e -> switchPanel("ListEmployees"));
        empItem5.addActionListener(e -> switchPanel("AddHealthInspection"));
        orderItem1.addActionListener(e -> switchPanel("AddOrder"));
        orderItem2.addActionListener(e -> switchPanel("GetCustomerOrderTotal"));
        orderItem3.addActionListener(e -> switchPanel("GetCustomerOrderDetails"));
        otherItem1.addActionListener(e -> switchPanel("MainMenu"));
        otherItem2.addActionListener(e -> {
            saveAllData();
            new IntegrityCheckThread(customers).saveDataAndHash(); // Save data and hash
            System.exit(0);
        });

        return jMenuBar;
    }


    /**
     * Main method to launch the CyprusDryClean management system.
     *
     * @param args Command-line arguments.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CyprusDryCleanMenu frame = new CyprusDryCleanMenu();
            frame.setVisible(true);
        });
    }
}
