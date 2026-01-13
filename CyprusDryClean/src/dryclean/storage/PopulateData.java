package dryclean.storage;

import dryclean.models.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/**
 * The {@code PopulateData} class serves as a pseudo-database for initializing data
 * in the {@code CyprusDryClean} application. It populates predefined employee and
 * customer data along with their associated orders and laundry items.
 *
 * @author Irem Ciloglu
 * @version 2.0
 */
public class PopulateData {
    /**
     * Date format used to display and parse dates in "dd/MM/yyyy" format.
     */
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    /**
     * Initializes the {@code CyprusDryClean} application with predefined employees,
     * customers, orders, and laundry items.
     *
     * @param app The {@code CyprusDryClean} instance to be populated with initial data.
     */
    public static void initializeData(CyprusDryClean app) {

        try {
            // employees
            HashMap<Date,String> health1 = new HashMap<Date, String>();
            health1.put(dateFormat.parse("01/02/2024"),"Employee has influenza");

            HashMap<Date,String> health2 = new HashMap<Date, String>();
            health2.put(dateFormat.parse("10/02/2024"),"Employee has flu");

            HashMap<Date,String> health3 = new HashMap<Date, String>();
            health3.put(dateFormat.parse("20/02/2024"),"Employee has sore throat");

            Employee emp1 = new Employee( "Alice", "Smith", dateFormat.parse("01/01/1980"),
                    "German", health1, dateFormat.parse("01/01/2025"));
            Employee emp2 = new Employee( "Bob", "Johnson", dateFormat.parse("02/02/1985"),
                    "English", health2, dateFormat.parse("01/03/2026"));
            Employee emp3 = new Employee( "Charlie", "Brown", dateFormat.parse("03/03/1990"),
                    "French", health3, dateFormat.parse("01/05/2026"));

            ArrayList<Employee> employees = new ArrayList<>();
            employees.add(emp1);
            employees.add(emp2);
            employees.add(emp3);
            app.setEmployees(employees);

            // customers, orders, laundry items

            Customer cus1 = new Unsubscribed( "David", "Wilson", dateFormat.parse("01/01/1980"),
                    dateFormat.parse("10/10/2010"));
            Order order1 = new Order(dateFormat.parse("10/10/2024"), true);
            LaundryItem item1 = new WetClean("Shirt", 2, 5.00, "No starch", emp1);
            LaundryItem item5 = new DryClean("Skirt", 3, 13.00, "No starch", emp1);

            Customer cus2 = new Subscribed( "Chad", "Peterman", dateFormat.parse("01/02/1980"),
                    dateFormat.parse("11/10/2024"), dateFormat.parse("11/10/2024"), 50.0);
            cus2.setSubscribed(true);
            Order order2 = new Order(dateFormat.parse("11/10/2024"), true);
            LaundryItem item2 = new WetClean("Jacket", 5, 15.00, "Coffee Stain", emp2);
            LaundryItem item6 = new DryClean("Jacket", 6, 15.00, "Coffee Stain", emp2);

            Customer cus3 = new Unsubscribed( "Maddy", "Gibson", dateFormat.parse("11/01/1987"),
                    dateFormat.parse("20/10/2024"));
            Order order3 = new Order(dateFormat.parse("20/10/2024"), true);
            LaundryItem item3 = new WetClean("Skirt", 8, 13.00, "Need for Monday", emp3);
            LaundryItem item7 = new DryClean("T-shirt", 9, 7.00, "Need for Monday", emp3);

            Customer cus4 = new Subscribed( "Pam", "Jackson", dateFormat.parse("01/12/1990"),
                    dateFormat.parse("11/10/2024"), dateFormat.parse("11/11/2024"), 60.0);
            cus4.setSubscribed(true);
            Order order4 = new Order(dateFormat.parse("11/10/2024"), true);
            LaundryItem item4 = new WetClean("Coat", 5, 15.00, "Coffee Stain", emp1);
            LaundryItem item8 = new DryClean("Coat", 7, 15.00, "Coffee Stain", emp2);

            order1.addLaundryItem(item1);
            order1.addLaundryItem(item5);
            cus1.putOrder(order1);

            order2.addLaundryItem(item2);
            order2.addLaundryItem(item6);
            cus2.putOrder(order2);

            order3.addLaundryItem(item3);
            order3.addLaundryItem(item7);
            cus3.putOrder(order3);

            order4.addLaundryItem(item4);
            order4.addLaundryItem(item8);
            cus4.putOrder(order4);

            ArrayList<Customer> customers = new ArrayList<>();
            customers.add(cus1);
            customers.add(cus2);
            customers.add(cus3);
            customers.add(cus4);

            app.setCustomers(customers);

        } catch (ParseException e) {
            System.out.println("Error parsing dates in dryclean.storage.PopulateData: " + e.getMessage());
        }
    }
}
