package dryclean.panels;

import dryclean.models.Employee;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * The {@code ListEmployees} class represents a panel for displaying the list of employees
 * in a tabular format. It fetches employee data from the parent and allows refreshing
 * the panel when new employees are added or updated.
 *
 * @author Irem Ciloglu
 * @version 4.0
 */
public class ListEmployees extends JPanel {
    private JTable empTable;
    private JScrollPane empTableScroll;
    private JPanel listEmployeesPanel;
    private EmployeeTableModel model;

    /**
     * Constructs the {@code ListEmployees} panel and initializes its components.
     * It sets up the employee table using data from the parent menu.
     *
     * @param parent The parent frame containing the list of employees.
     */
    public ListEmployees(CyprusDryCleanMenu parent) {
        createUIComponents();
        model = new EmployeeTableModel(parent.employees);
        empTable.setModel(model);
        listEmployeesPanel.removeAll();
        listEmployeesPanel.repaint();
        listEmployeesPanel.revalidate();
    }

    /**
     * Refreshes the panel to update the employee table with the latest data from the parent menu.
     *
     * @param parent The parent frame containing the updated list of employees.
     */
    public void refreshPanel(CyprusDryCleanMenu parent) {
        ArrayList<Employee> allEmployees = new ArrayList<>();
        allEmployees.addAll(parent.employees);

        EmployeeTableModel model = new EmployeeTableModel(allEmployees);
        empTable.setModel(model);
        empTable.revalidate();
        empTable.repaint();

        model.setEmployees(allEmployees); // Update the table model
    }

    /**
     * Initializes the UI components for the panel.
     */
    private void createUIComponents() {
        empTableScroll = new JScrollPane(empTable);
        add(empTableScroll);
        add(listEmployeesPanel);
    }
}

/**
 * The {@code EmployeeTableModel} class provides a custom table model for displaying
 * employee details in a JTable. It supports dynamic updates to the employee data.
 */
class EmployeeTableModel extends AbstractTableModel {
    private List<Employee> employees;
    private final String[] columnNames = {
            "Employee ID", "Name", "Surname", "Date of Birth", "Nationality",
            "Start Date", "Work Permit End Date", "Health Inspections"
    };

    /**
     * Constructs the {@code EmployeeTableModel} with the given list of employees.
     *
     * @param employees The list of employees to display in the table.
     */
    public EmployeeTableModel(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Returns the number of rows in the table, corresponding to the number of employees.
     *
     * @return The number of employees.
     */
    @Override
    public int getRowCount() {
        return employees.size();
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
     *
     * @param rowIndex The row index of the table.
     * @param columnIndex The column index of the table.
     * @return The value at the specified cell.
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Employee emp = employees.get(rowIndex);

        return switch (columnIndex) {
            case 0 -> emp.getId();
            case 1 -> emp.getName();
            case 2 -> emp.getSurname();
            case 3 -> emp.getDateOfBirth();
            case 4 -> emp.getNationality();
            case 5 -> emp.getStartDate();
            case 6 -> emp.getWorkPermitEndDate();
            case 7 -> emp.getHealthInspection();
            default -> null;
        };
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
     * Updates the employee data in the table model and notifies the table to refresh.
     *
     * @param employees The updated list of employees.
     */
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
        fireTableDataChanged(); // Notify the table that the data has changed
    }
}
