package dryclean.models;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
/**
 * The {@code Unsubscribed} class represents a customer in the CyprusDryClean system who does not
 * have a subscription. This class extends the {@code Customer} class and provides specific
 * behaviors for unsubscribed customers, including a loyalty-based discount calculation.
 *
 * @see Customer
 * @author Irem Ciloglu
 * @version 2.0
 */
public class Unsubscribed extends Customer {
    // Date format to display dates in "dd/MM/yyyy" format
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    /**
     * Default constructor initializing an {@code Unsubscribed} customer with default values.
     */
    public Unsubscribed() {
        super();
    }
    /**
     * Constructor to initialize an {@code Unsubscribed} customer with a name and surname.
     *
     * @param name    The first name of the customer.
     * @param surname The surname of the customer.
     */
    public Unsubscribed(String name, String surname) {
        super(name, surname);
    }
    /**
     * Constructor to initialize an {@code Unsubscribed} customer with a name, surname,
     * date of birth, and registration date.
     *
     * @param name             The first name of the customer.
     * @param surname          The surname of the customer.
     * @param dateOfBirth      The date of birth of the customer.
     * @param registrationDate The registration date of the customer.
     */
    public Unsubscribed(String name, String surname, Date dateOfBirth, Date registrationDate) {
        super(name, surname, dateOfBirth, registrationDate);
    }
    /**
     * Calculates the discount for an unsubscribed customer based on their registration date.
     * Customers registered for more than 10 years receive a 5% discount.
     *
     * @param cost The original cost before applying the discount.
     * @return The discounted cost if the customer is eligible, otherwise the original cost.
     */
    @Override
    public double calculateDiscount(double cost){
        LocalDate now = LocalDate.now();
        if(now.getYear() - getRegistrationDate().toInstant().atZone(ZoneId.systemDefault())
                .toLocalDate().getYear() > 10){
            return cost - cost*0.05;
        }
        return cost;
    }
    /**
     * Displays detailed information about the unsubscribed customer, including their total
     * orders count and registration date.
     */
    @Override
    public void getDetails(){
        System.out.println(super.toString() + "\nTotal Orders Count: " + getOrders().size() + "\nRegistration Date: " +
                dateFormat.format(getRegistrationDate()) );
    }
}
