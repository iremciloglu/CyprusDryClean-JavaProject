package dryclean.models;
/**
 * The {@code DryClean} class represents a laundry item that undergoes dry cleaning in the CyprusDryClean system.
 * This class extends {@code LaundryItem} and calculates the total cost of dry cleaning based on the price,
 * quantity, and an electricity rate factor.
 *
 * @see LaundryItem
 * @see Employee
 * @author Irem Ciloglu
 * @version 2.0
 */
public class DryClean extends LaundryItem{
    /**
     * Default constructor initializing a {@code DryClean} item with default values.
     */
    public DryClean() {
        super();
    }
    /**
     * Constructor to initialize a {@code DryClean} item with specified type, quantity, price, and notes.
     *
     * @param type     The type of laundry item (e.g., shirt, pants).
     * @param quantity The quantity of this type of laundry item.
     * @param price    The price per item.
     * @param notes    Additional notes or instructions for the laundry item.
     */
    public DryClean(String type, int quantity, double price, String notes) {
        super(type, quantity, price, notes);
    }
    /**
     * Constructor to initialize a {@code DryClean} item with specified type, quantity, price, notes,
     * and an assigned employee responsible for processing the item.
     *
     * @param type             The type of laundry item (e.g., shirt, pants).
     * @param quantity         The quantity of this type of laundry item.
     * @param price            The price per item.
     * @param notes            Additional notes or instructions for the laundry item.
     * @param assignedEmployee The employee assigned to process this laundry item.
     */
    public DryClean(String type, int quantity, double price, String notes, Employee assignedEmployee) {
        super(type, quantity, price, notes, assignedEmployee);
    }
    /**
     * Calculates the total cost for the dry cleaning item.
     * The cost is determined by multiplying the price, quantity, and the electricity rate.
     *
     * @return The total cost of the dry cleaning item.
     */
    @Override
    public double totalCost(){
        return electricityRate*getPrice()*getQuantity();
    }
}
