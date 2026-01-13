package dryclean.models;

import dryclean.storage.PopulateData;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * CyprusDryClean is a management system for a dry-cleaning company that handles employee,
 * customer, and order information. It provides functionalities for adding, deleting,
 * and listing employees and customers, as well as managing customer orders and laundry items.
 *
 * @author Irem Ciloglu
 * @version 2.0
 */
public class CyprusDryClean {
    // Date format to display dates in "dd/MM/yyyy" format
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    public ArrayList<Employee> employees;
    public ArrayList<Customer> customers;

    /**
     * Default constructor initializing empty lists of employees and customers.
     */
    public CyprusDryClean() {
        employees = new ArrayList<>();
        customers = new ArrayList<>();
        PopulateData.initializeData(this);
    }
    /**
     * Constructor initializing the system with a predefined list of employees.
     *
     * @param employees List of Employee objects to initialize the system.
     */
    public CyprusDryClean(ArrayList<Employee> employees) {
        this.employees = employees;
    }
    /**
     * Constructor initializing the system with predefined lists of employees and customers.
     *
     * @param employees List of Employee objects to initialize the system.
     * @param customers List of Customer objects to initialize the system.
     */
    public CyprusDryClean(ArrayList<Employee> employees, ArrayList<Customer> customers) {
        this.employees = employees;
        this.customers = customers;
    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }
    public void setEmployees(ArrayList<Employee> employees) {
        this.employees = employees;
    }
    public ArrayList<Customer> getCustomers() {
        return customers;
    }
    public void setCustomers(ArrayList<Customer> customers) {
        this.customers = customers;
    }

    // Main method
    public static void main(String[] args) {
        CyprusDryClean app = new CyprusDryClean();
        //PopulateData.initializeData(app);
        app.menu();
    }
    /**
     * Displays the menu to the user and executes the appropriate functions based on user input.
     */
    // menu
    public void menu() {
        Scanner scanner = new Scanner(System.in);
        dateFormat.setLenient(false);
        while (true) {
            System.out.println("\n--- CyprusDryClean Management System ---\n");
            System.out.println("1. Add Employee");
            System.out.println("2. Delete Employee");
            System.out.println("3. List Employee Details");
            System.out.println("4. List All Employees");
            System.out.println("5. Add Customer");
            System.out.println("6. Delete Customer");
            System.out.println("7. Get Customer Details");
            System.out.println("8. List All Customers");
            System.out.println("9. Add Order");
            System.out.println("10. Get Customer Order Details");
            System.out.println("11. Get Customer Order Total Cost");
            System.out.println("12. Add Subscription to a Customer");
            System.out.println("13. Add Health Inspection");
            System.out.println("14. Compare two Customers Liabilities");
            System.out.println("15. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            // With switch functionality, program takes the choice and calls to wanted function.
            switch (choice) {
                case 1 -> addEmployee();// Calls addEmployee function to add a new employee.
                case 2 -> {// First, takes the ID of the employee that will be deleted
                    // then, calls the deleteEmployee function and handles exception.
                    System.out.print("Enter Employee ID to delete: ");
                    try{
                        int empId = scanner.nextInt();
                        deleteEmployee(empId);
                    }catch (InputMismatchException e){
                        System.out.print("\nInvalid input.");
                        scanner.nextLine();
                    }
                }
                case 3 -> {// First, takes the ID of the employee whose details are wanted
                    // then, calls the listEmployeeDetails function and handles exception.
                    System.out.print("Enter Employee ID: ");
                    try{
                        int empId = scanner.nextInt();
                        listEmployeeDetails(empId);
                    }catch (InputMismatchException e){
                        System.out.print("\nInvalid input.");
                        scanner.nextLine();
                    }
                }
                case 4 -> listEmployees();// Displays all the employees and their details.
                case 5 -> addCustomer();// Calls addCustomer function to add a new customer.
                case 6 -> {// First, takes the ID of the customer that will be deleted
                    // then, calls the deleteCustomer function and handles exception.
                    System.out.print("Enter Customer ID to delete: ");
                    try{
                        int customerId = scanner.nextInt();
                        deleteCustomer(customerId);
                    }catch (InputMismatchException e){
                        System.out.print("\nInvalid input.");
                        scanner.nextLine();
                    }
                }
                case 7 -> {// First, takes the ID of the customer whose details are wanted
                    // then, calls the getCustomerDetails function and handles exception.
                    System.out.print("Enter Customer ID: ");
                    try{
                        int customerID = scanner.nextInt();
                        getCustomerDetails(customerID);
                    }catch (InputMismatchException e){
                        System.out.print("\nInvalid input.");
                        scanner.nextLine();
                    }
                }
                case 8 -> listCustomers();// Displays all the customers and their details.
                case 9 -> {// Takes the ID of the customer who made a new order, then calls putOrder function.
                    System.out.print("Enter Customer ID to add an order: ");
                    try{
                        int customerId = scanner.nextInt();
                        putOrder(customerId);
                    }catch (InputMismatchException e){
                        System.out.print("\nInvalid input.");
                        scanner.nextLine();
                    }
                }
                case 10 -> {// Takes the ID of the customer and the date of the order made
                    // to show the details of the orders that are made in a specific date
                    // by calling getCustomerOrderDetails function.
                    System.out.print("Enter Customer ID: ");
                    try{
                        int customerId = scanner.nextInt();
                        int check = 0;
                        for (Customer cus : customers) {
                           if (cus.getId() == customerId) {
                                check = 1;
                                break;
                            }
                        }
                        if (check == 0){
                            System.out.println("Customer with ID " + customerId + " is not exist.");
                            break;
                        }
                        System.out.print("Enter Order Date: ");
                        Date orderDate = null;
                        scanner.nextLine();
                        try {
                            orderDate = dateFormat.parse(scanner.nextLine());
                        } catch (ParseException e) {
                            System.out.println("Please enter in correct format.");
                            break;
                        }
                        getCustomerOrderDetails(customerId, orderDate);
                    }catch (InputMismatchException e){
                        System.out.print("\nInvalid input.");
                        scanner.nextLine();
                    }
                }
                case 11 -> {// Takes the ID of the customer and the date of the order made
                    // to calculate the cost of the orders that are made in a specific date
                    // by calling getCustomerOrderTotalCost function.
                    System.out.print("Enter Customer ID: ");
                    try{
                        int customerId = scanner.nextInt();
                        int check = 0;
                        for (Customer cus : customers) {
                            if (cus.getId() == customerId) {
                                check = 1;
                                break;
                            }
                        }
                        if (check == 0){
                            System.out.println("Customer with ID " + customerId + " is not exist.");
                            break;
                        }
                        System.out.print("Enter Order Date: ");
                        Date orderDate = null;
                        scanner.nextLine();
                        try {
                            orderDate = dateFormat.parse(scanner.nextLine());
                        } catch (ParseException e) {
                            System.out.println("Please enter in correct format.");
                            break;
                        }
                        getCustomerOrderTotalCost(customerId, orderDate);
                    }catch (InputMismatchException e){
                        System.out.print("\nInvalid input.");
                        scanner.nextLine();
                    }
                }
                case 12-> {
                    System.out.print("Enter Customer ID to add subscription: ");
                    try{
                        int customerId = scanner.nextInt();
                        subscription(customerId);
                    }catch (InputMismatchException e){
                        System.out.print("\nInvalid input.");
                        scanner.nextLine();
                    }
                }
                case 13-> {
                    System.out.println("Enter the employee to add health inspection: ");
                    try{
                        int empId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Enter explanation for health inspection: ");
                        String explanation = scanner.nextLine();
                        addHealthInspection(empId, explanation);
                    }catch (InputMismatchException e){
                        System.out.print("\nInvalid input.");
                        scanner.nextLine();
                    }
                }
                case 14-> {
                    System.out.print("Enter First Customer ID: ");
                    try{
                        int customerId1 = scanner.nextInt();
                        System.out.print("Enter Second Customer ID: ");
                        try{
                            int customerId2 = scanner.nextInt();
                            compareCustomerLiability(customerId1, customerId2);
                        }catch (InputMismatchException e){
                            System.out.print("\nInvalid input.");
                            scanner.nextLine();
                        }
                    }catch (InputMismatchException e){
                        System.out.print("\nInvalid input.");
                        scanner.nextLine();
                    }
                }
                case 15 -> exit();
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Employee
    /**
     * Adds a new employee to the system after validating input. Requires name, surname, date of birth,
     * and start date in dd/MM/yyyy format.
     */
    public void addEmployee() {
        dateFormat.setLenient(false);// To make sure data format is correct.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        String empName = scanner.nextLine();
        // Checks if Name input is in correct format.
        while((empName.isEmpty() || empName.equals(" ") || !empName.matches("[A-Za-z\\s-]+"))){
            System.out.print("\nPlease enter in correct format.");
            System.out.print("\nEnter Employee Name: ");
            empName = scanner.nextLine();
        }
        System.out.print("Enter Employee Surname: ");
        String empSurname = scanner.nextLine();
        // Checks if Surname input is in correct format.
        while((empSurname.isEmpty() || empSurname.equals(" ") || !empSurname.matches("[A-Za-z\\s-]+"))){
            System.out.print("\nPlease enter in correct format.");
            System.out.print("\nEnter Employee Surname: ");
            empSurname = scanner.nextLine();
        }
        System.out.print("Enter Employee Nationality: ");
        String empNat = scanner.nextLine();
        // Checks if Surname input is in correct format.
        while((empNat.isEmpty() || empNat.equals(" ") || !empNat.matches("[A-Za-z\\s-]+"))){
            System.out.print("\nPlease enter in correct format.");
            System.out.print("\nEnter Employee Nationality: ");
            empNat = scanner.nextLine();
        }
        boolean check = false;// To check if Date inputs are in correct format.
        while(!check)
        {
            System.out.print("Enter Employee Date of Birth(dd/mm/yyyy): ");
            String empDOB = scanner.nextLine();
            System.out.print("Enter Employee Start Date(dd/mm/yyyy): ");
            String empStartDate = scanner.nextLine();
            System.out.print("Enter Employee Work Permit End Date(dd/mm/yyyy): ");
            String empWorkPermitEndDate = scanner.nextLine();
            try {
                Employee newEmp = new Employee(empName, empSurname, empNat, dateFormat.parse(empDOB),
                        dateFormat.parse(empStartDate), dateFormat.parse(empWorkPermitEndDate));
                this.employees.add(newEmp);// If everything is in the correct format, it adds the new employee.
                System.out.println("Employee is added.");
                check = true;
            } catch (ParseException e) {
                System.out.println("Please enter in correct format.");
            }
        }
    }
    /**
     * Deletes an employee by their unique employee ID.
     *
     * @param empId Employee ID to identify the employee to delete.
     */
    public void deleteEmployee(int empId) {
        int check = 0;// To check if the employee with given ID is exist.
        for (Employee emp : employees) {
            if (emp.getId() == empId) {
                check  = 1;
                employees.remove(emp);
                System.out.println("Employee is deleted.");
                break;
            }
        }
        if (check == 0)
            System.out.println("Employee with ID " + empId + " is not exist.");
    }
    /**
     * Lists the details of an employee by their unique employee ID.
     *
     * @param empId Employee ID to identify the employee whose details to display.
     */
    public void listEmployeeDetails(int empId) {
        int check = 0;// To check if the employee with given ID is exist.
        for (Employee emp : employees) {
            if (emp.getId() == empId) {
                emp.getDetails();
                check  = 1;
                break;
            }
        }
        if (check == 0)
            System.out.println("Employee with ID " + empId + " is not exist.");
    }
    /**
     * Lists all employees currently in the system.
     */
    public void listEmployees() {
        for (Employee emp : employees) {
            emp.getDetails();
            }
    }

    // Customer
    /**
     * Adds a new customer to the system after validating input. Requires name, surname, DoB and subscription info.
     */
    public void addCustomer() {
        Scanner scanner = new Scanner(System.in);

        while(true) {
            System.out.print("Enter Customer Name: ");
            String cusName = scanner.nextLine();
            // Checks if Name input is in correct format.
            while((cusName.isEmpty() || cusName.equals(" ") || !cusName.matches("[A-Za-z\\s-]+"))){
                System.out.print("\nPlease enter in correct format.");
                System.out.print("\nEnter Customer Name: ");
                cusName = scanner.nextLine();
            }
            System.out.print("Enter Customer Surname: ");
            String cusSurname = scanner.nextLine();
            // Checks if Surname input is in correct format.
            while((cusSurname.isEmpty() || cusSurname.equals(" ") || !cusSurname.matches("[A-Za-z\\s-]+"))){
                System.out.print("\nPlease enter in correct format.");
                System.out.print("\nEnter Customer Surname: ");
                cusSurname = scanner.nextLine();
            }

            boolean check = false;// To check if Date input is in correct format.
            Date cusDOBFormatted = null;
            while(!check) {
                try{
                    System.out.print("Enter Customer Date of Birth(dd/mm/yyyy): ");
                    String cusDOB = scanner.nextLine();
                    cusDOBFormatted = dateFormat.parse(cusDOB);
                    check = true;
                } catch (ParseException e) {
                    System.out.println("Please enter in correct format.");
                }
            }
            Date currentDate = new Date();// Sets the current as the registration date.
            System.out.print("\nDoes Customer want to subscribe(Y/N): ");
            String isSubscribed = scanner.nextLine();
            if (Objects.equals(isSubscribed, "Y") || Objects.equals(isSubscribed, "y")) {

                // creating the subscribed customer, it sets current date as subscription date and registration date since it's newly added
                Subscribed newCus = new Subscribed(cusName, cusSurname, cusDOBFormatted, currentDate,
                        currentDate);
                newCus.setSubscribed(true);
                System.out.print("\nDoes Customer want to enter deposit(Y/N): ");
                String enterDeposit  = scanner.nextLine();
                // asks if customer wants to enter the deposit, if so takes the input
                if (Objects.equals(enterDeposit, "Y") || Objects.equals(enterDeposit, "y")) {
                    System.out.print("Enter the deposit paid : ");
                    double depositPaid = scanner.nextDouble();

                    while(depositPaid < newCus.minDeposit ){
                        System.out.print("Enter the deposit paid higher then " + newCus.minDeposit + " : ");
                        depositPaid = scanner.nextDouble();
                    }
                    newCus.setDepositPaid(depositPaid);
                }
                this.customers.add(newCus);
                System.out.println("Customer is added.");
                break;
            } else if (Objects.equals(isSubscribed, "N") || Objects.equals(isSubscribed, "n")) {
                // creating the unsubscribed customer
                Customer newCus = new Unsubscribed(cusName, cusSurname, cusDOBFormatted, currentDate);
                this.customers.add(newCus);
                System.out.println("Customer is added.");
                break;
            } else {
                System.out.print(" Wrong input.");
                scanner.nextLine();
            }
        }
    }
    /**
     * Deletes a customer by their unique customer ID.
     *
     * @param customerId Customer ID to identify the customer to delete.
     */
    public void deleteCustomer(int customerId) {
        int check = 0;// To check if the customer with given ID is exist.
        for (Customer cus : customers) {
           if (cus.getId() == customerId) {
                check = 1;
                customers.remove(cus);
                System.out.println("Customer is deleted.");
                break;
            }
        }
        if (check == 0)
            System.out.println("Customer with ID " + customerId + " is not exist.");
    }
    /**
     * Displays the details of a customer by their unique customer ID.
     *
     * @param customerId Customer ID to identify the customer whose details to display.
     */
    public void getCustomerDetails(int customerId) {
        int check = 0;// To check if the customer with given ID is exist.
        for (Customer cus : customers) {
            if (cus.getId() == customerId) {
                check = 1;
                cus.getDetails();
                break;
            }
        }
        if (check == 0)
            System.out.println("Customer with ID " + customerId + " is not exist.");
    }
    /**
     * Lists all customers currently in the system.
     */
    public void listCustomers() {
        for (Customer cus : customers) {
                cus.getDetails();
        }
    }

    // Order
    /**
     * Creates and assigns a new order to a customer, including the input of laundry items,
     * payment status, and order date.
     *
     * @param customerId Customer ID to identify the customer placing the order.
     */
    public void putOrder(int customerId) {
        dateFormat.setLenient(false);// To take the dates in correct format.
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();
        Order newOrder = new Order();
        int check1 = 0;// To check if the customer with given ID is exist.
        for (Customer cus : customers) {
            if (cus.getId() == customerId) {
                check1 = 1;
                System.out.print("Enter Order Date: ");
                String orderDate = scanner.nextLine();
                // To check if date is in correct format.
                try {
                    newOrder.setOrderDate(dateFormat.parse(orderDate));
                } catch (ParseException e) {
                    System.out.println("Please enter in correct format.");
                    break;
                }
                while(true){// To check if isPaid in correct format.
                    System.out.print(" Is it paid(Y/N): ");
                    String paid = scanner.nextLine();
                    if (Objects.equals(paid, "Y") || Objects.equals(paid, "y")){
                        newOrder.setIsPaid(true);
                        break;
                    } else if (Objects.equals(paid, "N") || Objects.equals(paid, "n")) {
                        newOrder.setIsPaid(false);
                        break;
                    } else{
                        System.out.print(" Wrong input.");
                        scanner.nextLine();
                    }
                }

                System.out.print("How many laundry item is in the order: ");
                int itemCount = scanner.nextInt();
                while(itemCount < 0 ){// To check if user enters a valid input.
                    System.out.print("\nEnter a valid input.");
                    scanner.nextLine();
                    System.out.print("\nHow many laundry item is in the order: ");
                    itemCount = scanner.nextInt();
                }
                int i = 0;
                while(i < itemCount){// Takes laundry item inputs as many as itemCount.
                    scanner.nextLine();
                    System.out.print("Enter laundry type: ");
                    String type = scanner.nextLine();
                    // To check if Type is in correct format.
                    while( (type.isEmpty() || type.equals(" ") || !type.matches("[A-Za-z\\s-]+"))){
                        System.out.print("\nInvalid input. Enter laundry type: ");
                        type = scanner.nextLine();
                        scanner.nextLine();
                    }
                    System.out.print("\nEnter laundry quantity: ");
                    int quantity = scanner.nextInt();
                    // To check if Quantity is in correct format.
                    while(quantity < 0){
                        System.out.print("\nInvalid input. Enter laundry quantity: ");
                        quantity = scanner.nextInt();
                        scanner.nextLine();
                    }
                    System.out.print("\nEnter laundry price: ");
                    double price = scanner.nextDouble();
                    // To check if Price is in correct format.
                    while(price < 0){
                        System.out.print("\nInvalid input. Enter laundry price: ");
                        price = scanner.nextDouble();
                        scanner.nextLine();
                    }
                    scanner.nextLine();
                    System.out.print("\nEnter laundry notes: ");
                    String notes = scanner.nextLine();
                    // To check if Notes is in correct format.
                    while( (notes.isEmpty() || notes.equals(" ") || !notes.matches("[A-Za-z\\s-]+"))){
                        System.out.print("\nInvalid input. Enter laundry notes: ");
                        notes = scanner.nextLine();
                        scanner.nextLine();
                    }

                    int dryCheck = 0;
                    while(true){// To check if isDry in correct format.
                        System.out.print("\nIs it dry clean(Y/N): ");
                        String isDry = scanner.nextLine();
                        if (Objects.equals(isDry, "Y") || Objects.equals(isDry, "y")){
                            dryCheck = 1;
                            break;
                        } else if (Objects.equals(isDry, "N") || Objects.equals(isDry, "n")) {
                            break;
                        } else{
                            System.out.print(" Wrong input.");
                            scanner.nextLine();
                        }
                    }
                    // Creates a new LaundryItem according to isDry input.
                    LaundryItem newItem;
                    if (dryCheck == 0){
                        newItem = new WetClean(type, quantity, price, notes);
                    }
                    else{
                        newItem = new DryClean(type, quantity, price, notes);
                    }

                    Random rand = new Random();
                    // Randomly decides on assignedEmployee.
                    int assignedEmpId = rand.nextInt(employees.size());
                    int check2 = 0;// To check if assginedEmployee with random id exists.
                    while(check2 == 0){
                        for (Employee emp : employees) {
                            if (emp.getId() == assignedEmpId) {
                                check2 = 1;
                                newItem.setAssignedEmployee(emp);
                                break;
                            }
                            else {
                                assignedEmpId = rand.nextInt(employees.size());
                            }
                        }
                    }
                    newOrder.addLaundryItem(newItem);// Adds new item to the new order.
                    i++;
                    System.out.println("Item is added.");
                }
                cus.putOrder(newOrder);// Adds new order to the customer.
                System.out.println("Order is created.");
                break;
            }
        }
        if (check1 == 0)
            System.out.println("Customer with ID " + customerId + " is not exist.");
    }
    /**
     * Retrieves the details of a customer's order on a specified date.
     *
     * @param customerId Customer ID to identify the customer whose order details to display.
     * @param orderDate Date of the order to display.
     */
    public void getCustomerOrderDetails(int customerId, Date orderDate) {
        for (Customer cus : customers) {
            if (cus.getId() == customerId) {// Finds the customer with given id.
                ArrayList<Order> wantedOrders = new ArrayList<>();// A list of orders to keep the orders in wanted date.
                int orderCount = 0;// To count the order number.
                for (Order order : cus.getOrders()) {
                    if (order.getOrderDate().compareTo(orderDate) == 0) {// Find the orders in given date.
                        orderCount++;
                        wantedOrders.add(order);
                    }
                }
                System.out.println("There are " + orderCount + " orders at " + dateFormat.format(orderDate) + " .");

                for (Order order : wantedOrders) {
                    System.out.println(order.toString());
                }
                break;
            }
        }
    }
    /**
     * Retrieves the total cost of a customer's order on a specified date.
     *
     * @param customerId Customer ID to identify the customer whose order total cost to display.
     * @param orderDate Date of the order for which the cost is to be calculated.
     */
    public void getCustomerOrderTotalCost(int customerId, Date orderDate) {
        DecimalFormat df = new DecimalFormat("#.00");
        for (Customer cus : customers) {
           if (cus.getId() == customerId) {// Finds the customer with given id.
                for (Order order : cus.getOrders()) {
                    if (order.getOrderDate().compareTo(orderDate) == 0)// Find the orders in given date.
                        System.out.println("Total cost for this order is " + df.format(cus.calculateDiscount(order.totalOrderCost())) +" £.");
                }
                break;
            }
        }
    }
    /**
     * Adds a health inspection record for an employee.
     *
     * @param empID Employee ID to identify the employee.
     * @param explanation Description of the health inspection.
     */
    public void addHealthInspection(int empID, String explanation) {
        HashMap<Date,String> healthInspection = new HashMap<Date, String>();
        int check = 0;// To check if the employee with given ID is exist.
        Date currentDate = new Date();// Takes current date as the inspection date
        for (Employee emp : employees) {
            if (emp.getId() == empID) {
                check  = 1;
                // Adds the inspection to the employee
                healthInspection.put(currentDate, explanation);
                emp.setHealthInspection(healthInspection);
                System.out.println("Health inspection is added.");
                break;
            }
        }
        if (check == 0)
            System.out.println("Employee with ID " + empID + " is not exist.");
    }
    /**
     * Compares the liabilities (income generation) of two customers.
     *
     * @param customerId1 ID of the first customer.
     * @param customerId2 ID of the second customer.
     */
    public void compareCustomerLiability(int customerId1, int customerId2){
        int result;
        int check1 = 0;// To check if the customer1 with given ID is exist.
        int check2 = 0;// To check if the customer2 with given ID is exist.
        for (Customer cus1 : customers) {
            if (cus1.getId() == customerId1) {// Finds the customer1 with given id.
                check1 = 1;
                for (Customer cus2 : customers) {
                    if (cus2.getId() == customerId2) {// Finds the customer2 with given id.
                        check2 = 1;
                        result = cus1.compareTo(cus2);// Compares their total costs
                        if(result == 1)
                            System.out.println(" Customer with ID " + customerId1 + " brings " +
                            (cus1.calculateTotalOrderIncome() - cus2.calculateTotalOrderIncome()) + " £ more income.");
                        else if(result == -1)
                            System.out.println(" Customer with ID " + customerId2 + " brings " +
                        (cus2.calculateTotalOrderIncome() - cus1.calculateTotalOrderIncome()) + " £ more income.");
                        else
                            System.out.println(" Customers bring same income.");
                        break;
                    }
                }
                break;
            }
        }
        if (check1 == 0)
            System.out.println("Customer with ID " + customerId1 + " is not exist.");
        if (check2 == 0)
            System.out.println("Customer with ID " + customerId2 + " is not exist.");
    }
    /**
     * Subscribes a customer to the service.
     *
     * @param customerId Customer ID to identify the customer.
     */
    public void subscription(int customerId){
        int check = 0;// To check if the customer with given ID is exist.
        for (Customer cus : customers) {
            if (cus.getId() == customerId) {
                check = 1;
                if(!cus.getSubscribed()){
                    cus.setSubscribed(true);// Sets the isSubscribed true
                    System.out.println("Customer subscribes now.");
                }
                else
                    System.out.println("Customer already subscribes.");
                break;
            }
        }
        if (check == 0)
            System.out.println("Customer with ID " + customerId + " is not exist.");
    }
    /**
     * Exits the application.
     */
    public void exit() {
        System.out.println("Exiting the application.");
        System.exit(0);
    }
}

