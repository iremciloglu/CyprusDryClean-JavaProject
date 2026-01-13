package dryclean.models;

import java.text.SimpleDateFormat;
import java.util.Date;
/**
 * The {@code Subscribed} class represents a customer in the CyprusDryClean system who has a subscription.
 * Subscribed customers benefit from discounts on their orders and can pay a deposit upon subscribing.
 * This class extends the {@code Customer} class and includes specific behaviors for subscribed customers.
 *
 * @see Customer
 * @see Order
 * @see LaundryItem
 * @see Unsubscribed
 *
 * @author Irem Ciloglu
 * @version 2.0
 */
public class Subscribed extends Customer{
    // Date format to display dates in "dd/MM/yyyy" format
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    private Date subscriptionDate;
    private double depositPaid;
    /**
     * Default constructor initializing a {@code Subscribed} customer with default values.
     */
    public Subscribed(){
        super();
    }
    /**
     * Constructor to initialize a {@code Subscribed} customer with a subscription date and deposit paid.
     *
     * @param subscriptionDate The date the customer subscribed.
     * @param depositPaid      The deposit paid by the customer.
     */
    public Subscribed(Date subscriptionDate, double depositPaid) {
        this.subscriptionDate = subscriptionDate;
        this.depositPaid = depositPaid;
    }
    /**
     * Constructor to initialize a {@code Subscribed} customer with all attributes, including dates and deposit.
     *
     * @param name             The first name of the customer.
     * @param surname          The surname of the customer.
     * @param dateOfBirth      The date of birth of the customer.
     * @param registrationDate The registration date of the customer.
     * @param subscriptionDate The date the customer subscribed.
     * @param depositPaid      The deposit paid by the customer.
     */
    public Subscribed(String name, String surname, Date dateOfBirth, Date registrationDate, Date subscriptionDate, double depositPaid) {
        super(name, surname, dateOfBirth, registrationDate);
        this.subscriptionDate = subscriptionDate;
        this.depositPaid = depositPaid;
    }
    /**
     * Constructor to initialize a {@code Subscribed} customer with a default deposit.
     *
     * @param name             The first name of the customer.
     * @param surname          The surname of the customer.
     * @param dateOfBirth      The date of birth of the customer.
     * @param registrationDate The registration date of the customer.
     * @param subscriptionDate The date the customer subscribed.
     */
    public Subscribed(String name, String surname, Date dateOfBirth, Date registrationDate, Date subscriptionDate) {
        super(name, surname, dateOfBirth, registrationDate);
        this.subscriptionDate = subscriptionDate;
        this.depositPaid = this.minDeposit;
    }

    public Date getSubscriptionDate() {
        return subscriptionDate;
    }

    public void setSubscriptionDate(Date subscriptionDate) {
        this.subscriptionDate = subscriptionDate;
    }

    public double getDepositPaid() {
        return depositPaid;
    }

    public void setDepositPaid(double depositPaid) {
        this.depositPaid = depositPaid;
    }
    /**
     * Calculates a discount for subscribed customers.
     * Subscribed customers receive a 10% discount on their orders.
     *
     * @param cost The original cost before applying the discount.
     * @return The discounted cost.
     */
    @Override
    public double calculateDiscount(double cost){
        return cost - cost*0.1;
    }

    /**
     * Displays detailed information about the subscribed customer, including total orders count,
     * subscription date, registration date, and deposit paid.
     */
    @Override
    public void getDetails(){
        System.out.println(super.toString() + "\nTotal Orders Count: " + getOrders().size() +
                "\nSubscription Date: " + dateFormat.format(
                subscriptionDate) + "\nRegistration Date: " + dateFormat.format(getRegistrationDate()) +
                "\n Deposit Paid: " + depositPaid);
    }
}
