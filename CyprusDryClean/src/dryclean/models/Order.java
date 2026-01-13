package dryclean.models;

import dryclean.models.LaundryItem;

import java.util.ArrayList;
import java.util.Date;
/**
 * The {@code Order} class represents a customer order in the CyprusDryClean system.
 * Each order includes details such as the order date, payment status, and a list of associated
 * laundry items. The class provides methods for managing laundry items and calculating the total cost of the order.
 *
 * @see LaundryItem
 * @author Irem Ciloglu
 * @version 2.0
 */
public class Order {
    private Date orderDate;
    private boolean isPaid;
    private ArrayList<LaundryItem> laundryItems;
    /**
     * Default constructor initializing an {@code Order} with an empty list of laundry items.
     */
    public Order() {
        this.laundryItems = new ArrayList<>();
    }
    /**
     * Constructor to initialize an {@code Order} with a specified order date.
     *
     * @param orderDate The date the order was placed.
     */
    public Order(Date orderDate) {
        this.orderDate = orderDate;
        this.laundryItems = new ArrayList<>();
    }
    /**
     * Constructor to initialize an {@code Order} with a specified order date and payment status.
     *
     * @param orderDate The date the order was placed.
     * @param isPaid    Indicates whether the order has been paid.
     */
    public Order(Date orderDate, boolean isPaid) {
        this.orderDate = orderDate;
        this.isPaid = isPaid;
        this.laundryItems = new ArrayList<>();
    }

    /**
     * Adds a laundry item to the order.
     *
     * @param item The {@code LaundryItem} object to add to the order.
     */
    public void addLaundryItem(LaundryItem item) {
        laundryItems.add(item);
    }

    /**
     * Calculates the total cost of all laundry items in the order.
     *
     * @return The total cost of the order.
     */
    public double totalOrderCost() {
        double total = 0;
        for (LaundryItem item : laundryItems) {
            total += item.totalCost();
        }
        return total;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public boolean getIsPaid() {
        return isPaid;
    }

    public void setIsPaid(boolean paid) {
        isPaid = paid;
    }

    public ArrayList<LaundryItem> getLaundryItems() {
        return laundryItems;
    }

    public void setLaundryItems(ArrayList<LaundryItem> laundryItems) {
        this.laundryItems = laundryItems;
    }

    /**
     * Returns a string representation of the order, including payment status and laundry items.
     *
     * @return A formatted string representing the order's details.
     */
    @Override
    public String toString() {
        return "\nPaid: " + isPaid + "\n Laundry Items: "+ laundryItems.toString();
    }
}
