package dryclean.models;

import dryclean.interfaces.CleaningStyle;
import dryclean.models.Employee;

/**
 * The {@code LaundryItem} class represents an individual laundry item in the CyprusDryClean system.
 * Each item includes attributes such as type, quantity, price per item, additional notes, and an
 * assigned employee responsible for processing the item. This is an abstract class that defines
 * common behaviors for all types of laundry items and is intended to be extended by specific cleaning styles.
 *
 * @see CleaningStyle
 * @see Employee
 * @author Irem
 * @version 2.0
 */
public abstract class LaundryItem implements CleaningStyle {
    private String type;
    private int quantity;
    private double price;
    private String notes;
    private Employee assignedEmployee;
    /**
     * Default constructor initializing a {@code LaundryItem} with default values.
     * Quantity and price are set to zero, and a default {@code Employee} object is assigned.
     */

    public LaundryItem() {
        this.quantity = 0;
        this.price = 0.0;
        this.assignedEmployee = new Employee();
    }
    /**
     * Constructor to initialize a {@code LaundryItem} with specified type, quantity, price, and notes.
     *
     * @param type     The type of laundry item (e.g., shirt, pants).
     * @param quantity The quantity of this type of laundry item.
     * @param price    The price per item.
     * @param notes    Additional notes or instructions for the laundry item.
     */
    public LaundryItem(String type, int quantity, double price, String notes) {
        this.type = type;
        this.quantity = quantity;
        this.price = price;
        this.notes = notes;
    }
    /**
     * Constructor to initialize a {@code LaundryItem} with specified type, quantity, price, notes, and assigned employee.
     *
     * @param type             The type of laundry item (e.g., shirt, pants).
     * @param quantity         The quantity of this type of laundry item.
     * @param price            The price per item.
     * @param notes            Additional notes or instructions for the laundry item.
     * @param assignedEmployee The employee assigned to process this laundry item.
     */
    public LaundryItem(String type, int quantity, double price, String notes, Employee assignedEmployee) {
        this.type = type;
        this.quantity = quantity;
        this.price = price;
        this.notes = notes;
        this.assignedEmployee = assignedEmployee;
    }

    // Getters and setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Employee getAssignedEmployee() {
        return assignedEmployee;
    }

    public void setAssignedEmployee(Employee assignedEmployee) {
        this.assignedEmployee = assignedEmployee;
    }
    /**
     * Abstract method to calculate the total cost for this laundry item based on its price and quantity.
     *
     * @return The total cost for this laundry item.
     */
    public abstract double totalCost();

    /**
     * Returns a string representation of the laundry item, including its type and quantity.
     *
     * @return A formatted string representing the laundry item.
     */
    @Override
    public String toString() {
        return "\nType: " + type + "\n Quantity: " + quantity;
    }
}
