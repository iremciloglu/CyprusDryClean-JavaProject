package dryclean.panels;

import dryclean.models.Customer;
import dryclean.models.Subscribed;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * The {@code ListCustomers} class provides a GUI panel for displaying all customers
 * (both subscribed and unsubscribed) in a tabular format.
 * It retrieves customer details from the parent frame and uses a custom table model.
 *  @author Irem Ciloglu
 *  @version 4.0
 */
public class ListCustomers extends JPanel {
    private JPanel listCustomersPanel;
    private JTable cusTable;
    private JScrollPane cusTableScroll;
    private CustomerTableModel model;

    /**
     * Constructs the {@code ListCustomers} panel and initializes its components.
     * It combines subscribed and unsubscribed customers and displays them in a table.
     *
     * @param parent The parent frame containing customer data.
     */
    public ListCustomers(CyprusDryCleanMenu parent) {
        createUIComponents();
        ArrayList<Customer> allCustomers = new ArrayList<>();
        allCustomers.addAll(parent.subscribedCustomers);
        allCustomers.addAll(parent.unsubscribedCustomers);
        model = new CustomerTableModel(allCustomers);
        cusTable.setModel(model);
        listCustomersPanel.removeAll();
        listCustomersPanel.repaint();
        listCustomersPanel.revalidate();
    }
    /**
     * Updates the table with the latest customer data.
     *
     * @param parent The parent frame containing updated customer data.
     */
    public void refreshPanel(CyprusDryCleanMenu parent) {
        ArrayList<Customer> allCustomers = new ArrayList<>();
        allCustomers.addAll(parent.subscribedCustomers);
        allCustomers.addAll(parent.unsubscribedCustomers);
        CustomerTableModel model = new CustomerTableModel(allCustomers);
        cusTable.setModel(model);
        cusTable.revalidate();
        cusTable.repaint();

        model.setCustomers(allCustomers); // Update the table model
    }
    /**
     * Initializes the UI components for the {@code ListCustomers} panel.
     */
    private void createUIComponents() {
        cusTableScroll = new JScrollPane(cusTable);
        add(cusTableScroll);
        add(listCustomersPanel);
    }
}

/**
 * The {@code CustomerTableModel} class is a custom table model for displaying customer details.
 * It supports both subscribed and unsubscribed customers with their respective fields.
 */
class CustomerTableModel extends AbstractTableModel {

    private List<Customer> customers;
    private final String[] columnNames = {
            "Customer ID", "Name", "Surname", "Date of Birth", "Registration Date",
            "Orders", "Subscription", "Subscription Date", "Deposit Paid"
    };

    /**
     * Constructs a {@code CustomerTableModel} with the given list of customers.
     *
     * @param customers The list of customers to display in the table.
     */
    CustomerTableModel(List<Customer> customers) {
        this.customers = customers;
    }

    /**
     * Returns the number of rows in the table, corresponding to the number of customers.
     *
     * @return The number of customers.
     */
    @Override
    public int getRowCount() {
        return customers.size();
    }

    /**
     * Returns the number of columns in the table.
     *
     * @return The number of columns.
     */
    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    /**
     * Returns the value at a specific row and column in the table.
     * The fields differ based on whether the customer is subscribed or unsubscribed.
     *
     * @param rowIndex    The row index of the table.
     * @param columnIndex The column index of the table.
     * @return The value at the specified cell.
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Customer customer = customers.get(rowIndex);
        if (customer instanceof Subscribed) {
            return switch (columnIndex) {
                case 0 -> customer.getId();
                case 1 -> customer.getName();
                case 2 -> customer.getSurname();
                case 3 -> customer.getDateOfBirth();
                case 4 -> customer.getRegistrationDate();
                case 5 -> customer.getOrders();
                case 6 -> true;
                case 7 -> ((Subscribed) customer).getSubscriptionDate();
                case 8 -> ((Subscribed) customer).getDepositPaid();
                default -> null;
            };
        } else {
            return switch (columnIndex) {
                case 0 -> customer.getId();
                case 1 -> customer.getName();
                case 2 -> customer.getSurname();
                case 3 -> customer.getDateOfBirth();
                case 4 -> customer.getRegistrationDate();
                case 5 -> customer.getOrders();
                case 6 -> false;
                default -> null;
            };
        }
    }

    /**
     * Returns the name of the column at the specified index.
     *
     * @param col The column index.
     * @return The column name.
     */
    public String getColumnName(int col) {
        return columnNames[col];
    }

    /**
     * Updates the customer list and refreshes the table.
     *
     * @param customers The updated list of customers.
     */
    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
        fireTableDataChanged(); // Notify the table that the data has changed
    }

}
