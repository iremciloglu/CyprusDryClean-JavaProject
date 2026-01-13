package dryclean.storage;

import dryclean.models.*;

import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/**
 * The {@code FileManagement} class provides utility methods for saving and loading data
 * related to customers and employees in the system. This includes reading from and writing
 * to binary files using Java's {@code DataInputStream} and {@code DataOutputStream}.
 * @author Irem Ciloglu
 * @version 3.0
 */
public class FileManagement {

    /**
     * Allows the user to select a file location using a file chooser dialog.
     *
     * @param defaultFileName The default file name to suggest in the file chooser.
     * @return The absolute path of the selected file or the default file name if the user cancels.
     */
    public static String chooseFileLocation(String defaultFileName) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Choose File Location for " + defaultFileName);
        fileChooser.setSelectedFile(new File(defaultFileName));
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

        int userSelection = fileChooser.showSaveDialog(null);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            return fileChooser.getSelectedFile().getAbsolutePath();
        } else {
            System.out.println("File selection cancelled. Using default location.");
            return defaultFileName;
        }
    }

    /**
     * Saves a list of subscribed customers to a file.
     *
     * @param subscribedCustomers The list of subscribed customers to save.
     * @param fileName            The name of the file to save the data to.
     */
    public static void saveSubscribedCustomers(ArrayList<Subscribed> subscribedCustomers, String fileName) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(fileName))) {
            for (Subscribed customer : subscribedCustomers) {
                dos.writeUTF(customer.getName());
                dos.writeUTF(customer.getSurname());
                dos.writeLong(customer.getDateOfBirth().getTime());
                dos.writeLong(customer.getSubscriptionDate().getTime());
                dos.writeDouble(customer.getDepositPaid());
                dos.writeInt(customer.getOrders().size());
                for (Order order : customer.getOrders()) {
                    dos.writeLong(order.getOrderDate().getTime());
                    dos.writeBoolean(order.getIsPaid());
                    dos.writeInt(order.getLaundryItems().size());
                    for (LaundryItem item : order.getLaundryItems()) {
                        dos.writeUTF(item.getType());
                        dos.writeInt(item.getQuantity());
                        dos.writeDouble(item.getPrice());
                        dos.writeUTF(item.getNotes());
                        dos.writeBoolean(item instanceof DryClean);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Saves a list of unsubscribed customers to a file.
     *
     * @param unsubscribedCustomers The list of unsubscribed customers to save.
     * @param fileName              The name of the file to save the data to.
     */
    public static void saveUnsubscribedCustomers(ArrayList<Unsubscribed> unsubscribedCustomers, String fileName) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(fileName))) {
            for (Unsubscribed customer : unsubscribedCustomers) {
                dos.writeUTF(customer.getName());
                dos.writeUTF(customer.getSurname());
                dos.writeLong(customer.getDateOfBirth().getTime());
                dos.writeLong(customer.getRegistrationDate().getTime());
                dos.writeInt(customer.getOrders().size());
                for (Order order : customer.getOrders()) {
                    dos.writeLong(order.getOrderDate().getTime());
                    dos.writeBoolean(order.getIsPaid());
                    dos.writeInt(order.getLaundryItems().size());
                    for (LaundryItem item : order.getLaundryItems()) {
                        dos.writeUTF(item.getType());
                        dos.writeInt(item.getQuantity());
                        dos.writeDouble(item.getPrice());
                        dos.writeUTF(item.getNotes());
                        dos.writeBoolean(item instanceof DryClean);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Saves a list of employees to a file.
     *
     * @param employees The list of employees to save.
     * @param fileName  The name of the file to save the data to.
     */
    public static void saveEmployees(ArrayList<Employee> employees, String fileName) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(fileName))) {
            for (Employee employee : employees) {
                dos.writeUTF(employee.getName());
                dos.writeUTF(employee.getSurname());
                dos.writeUTF(employee.getNationality());
                dos.writeLong(employee.getDateOfBirth().getTime());
                dos.writeLong(employee.getStartDate().getTime());
                dos.writeLong(employee.getWorkPermitEndDate().getTime());
                HashMap<Date, String> healthInspection = employee.getHealthInspection();
                if (healthInspection != null) {
                    dos.writeInt(healthInspection.size());
                    for (Date date : healthInspection.keySet()) {
                        dos.writeLong(date.getTime());
                        dos.writeUTF(healthInspection.get(date));
                    }
                } else {
                    dos.writeInt(0);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads subscribed customers from a file.
     *
     * @param fileName The name of the file to read from.
     * @return A list of subscribed customers.
     */
    public static ArrayList<Subscribed> loadSubscribedCustomers(String fileName) {
        ArrayList<Subscribed> subscribedCustomers = new ArrayList<>();
        try (DataInputStream dis = new DataInputStream(new FileInputStream(fileName))) {
            while (dis.available() > 0) {
                String name = dis.readUTF();
                String surname = dis.readUTF();
                Date dob = new Date(dis.readLong());
                Date subscriptionDate = new Date(dis.readLong());
                double deposit = dis.readDouble();
                Subscribed customer = new Subscribed(name, surname, dob, subscriptionDate, subscriptionDate, deposit);
                customer.setSubscribed(true);
                int orderCount = dis.readInt();
                for (int i = 0; i < orderCount; i++) {
                    Date orderDate = new Date(dis.readLong());
                    boolean isPaid = dis.readBoolean();
                    Order order = new Order(orderDate, isPaid);
                    int itemCount = dis.readInt();
                    for (int j = 0; j < itemCount; j++) {
                        String type = dis.readUTF();
                        int quantity = dis.readInt();
                        double price = dis.readDouble();
                        String notes = dis.readUTF();
                        boolean isDry = dis.readBoolean();
                        LaundryItem item = isDry ? new DryClean(type, quantity, price, notes) : new WetClean(type, quantity, price, notes);
                        order.addLaundryItem(item);
                    }
                    customer.putOrder(order);
                }
                subscribedCustomers.add(customer);
            }
        } catch (FileNotFoundException e) {
            System.out.println(fileName + " Not found. Creating a new file.");
            saveSubscribedCustomers(subscribedCustomers, fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return subscribedCustomers;
    }

    /**
     * Loads unsubscribed customers from a file.
     *
     * @param fileName The name of the file to read from.
     * @return A list of unsubscribed customers.
     */
    public static ArrayList<Unsubscribed> loadUnsubscribedCustomers(String fileName) {
        ArrayList<Unsubscribed> unsubscribedCustomers = new ArrayList<>();
        try (DataInputStream dis = new DataInputStream(new FileInputStream(fileName))) {
            while (dis.available() > 0) {
                String name = dis.readUTF();
                String surname = dis.readUTF();
                Date dob = new Date(dis.readLong());
                Date registrationDate = new Date(dis.readLong());
                Unsubscribed customer = new Unsubscribed(name, surname, dob, registrationDate);
                customer.setSubscribed(false);
                int orderCount = dis.readInt();
                for (int i = 0; i < orderCount; i++) {
                    Date orderDate = new Date(dis.readLong());
                    boolean isPaid = dis.readBoolean();
                    Order order = new Order(orderDate, isPaid);
                    int itemCount = dis.readInt();
                    for (int j = 0; j < itemCount; j++) {
                        String type = dis.readUTF();
                        int quantity = dis.readInt();
                        double price = dis.readDouble();
                        String notes = dis.readUTF();
                        boolean isDry = dis.readBoolean();
                        LaundryItem item = isDry ? new DryClean(type, quantity, price, notes) : new WetClean(type, quantity, price, notes);
                        order.addLaundryItem(item);
                    }
                    customer.putOrder(order);
                }
                unsubscribedCustomers.add(customer);
            }
        } catch (FileNotFoundException e) {
            System.out.println(fileName + " Not found. Creating a new file.");
            saveUnsubscribedCustomers(unsubscribedCustomers, fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return unsubscribedCustomers;
    }

    /**
     * Loads employees from a file.
     *
     * @param fileName The name of the file to read from.
     * @return A list of employees.
     */
    public static ArrayList<Employee> loadEmployees(String fileName) {
        ArrayList<Employee> employees = new ArrayList<>();
        try (DataInputStream dis = new DataInputStream(new FileInputStream(fileName))) {
            while (true) {
                try {
                    String name = dis.readUTF();
                    String surname = dis.readUTF();
                    String nationality = dis.readUTF();
                    Date dob = new Date(dis.readLong());
                    Date startDate = new Date(dis.readLong());
                    Date workPermitEndDate = new Date(dis.readLong());
                    int inspectionCount = dis.readInt();
                    HashMap<Date, String> healthInspection = new HashMap<>();
                    for (int i = 0; i < inspectionCount; i++) {
                        Date date = new Date(dis.readLong());
                        String explanation = dis.readUTF();
                        healthInspection.put(date, explanation);
                    }
                    Employee employee = new Employee(name, surname, nationality, dob, startDate, workPermitEndDate);
                    employee.setHealthInspection(healthInspection);
                    employees.add(employee);
                } catch (EOFException e) {
                    break;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println(fileName + " Not found. Creating a new file.");
            saveEmployees(employees, fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return employees;
    }
}
