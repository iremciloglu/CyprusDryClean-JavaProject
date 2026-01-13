package dryclean.models;
/**
 * The {@code WetClean} class represents a laundry item that undergoes wet cleaning in the CyprusDryClean system.
 * This class extends {@code LaundryItem} and calculates the total cost of wet cleaning based on
 * the price, quantity, water rate, and ironing rate.
 *
 * @see LaundryItem
 * @see Employee
 * @author Irem Ciloglu
 * @version 2.0
 */
public class WetClean extends LaundryItem{
    /**
     * Default constructor initializing a {@code WetClean} item with default values.
     */
    public WetClean() {
        super();
    }

    /**
     * Constructor to initialize a {@code WetClean} item with specified type, quantity, price, and notes.
     *
     * @param type     The type of laundry item (e.g., shirt, pants).
     * @param quantity The quantity of this type of laundry item.
     * @param price    The price per item.
     * @param notes    Additional notes or instructions for the laundry item.
     */
    public WetClean(String type, int quantity, double price, String notes) {
        super(type, quantity, price, notes);
    }
    /**
     * Constructor to initialize a {@code WetClean} item with specified type, quantity, price, notes,
     * and an assigned employee responsible for processing the item.
     *
     * @param type             The type of laundry item (e.g., shirt, pants).
     * @param quantity         The quantity of this type of laundry item.
     * @param price            The price per item.
     * @param notes            Additional notes or instructions for the laundry item.
     * @param assignedEmployee The employee assigned to process this laundry item.
     */
    public WetClean(String type, int quantity, double price, String notes, Employee assignedEmployee) {
        super(type, quantity, price, notes, assignedEmployee);
    }
    /**
     * Calculates the total cost for the wet cleaning item.
     * The cost is determined by the formula:
     * {@code (quantity * price * waterRate) + (quantity * ironingRate)}.
     *
     * @return The total cost of the wet cleaning item.
     */
    @Override
    public double totalCost(){
        return getQuantity()*getPrice()*waterRate + ironingRate*getQuantity();
    }
}
