package dryclean.models;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

/**
 * The {@code Employee} class represents an employee in the {@code CyprusDryClean} system.
 * Each employee has a unique ID, name, surname, nationality, date of birth, start date,
 * work permit end date, and a record of health inspections. This class extends the {@code User} class
 * and provides additional attributes and methods specific to employees.
 *
 * @see User
 * @author Irem Ciloglu
 * @version 2.0
 */
public class Employee extends User{
    // Date format to display dates in "dd/MM/yyyy" format.
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    private Date startDate;
    private String nationality;
    private HashMap<Date, String> healthInspection;
    private Date workPermitEndDate;


    /**
     * Default constructor for {@code Employee}, initializing the start date to the current date
     * and leaving other attributes as {@code null}.
     */
    public Employee() {
        super();
        this.startDate = new Date();
        this.healthInspection = null;
    }
    /**
     * Constructor to create an {@code Employee} with specified details.
     *
     * @param name The name of the employee.
     * @param surname The surname of the employee.
     * @param nationality The nationality of the employee.
     * @param dateOfBirth The date of birth of the employee.
     * @param startDate The start date of employment.
     * @param workPermitEndDate The date when the employee's work permit ends.
     */
    public Employee(String name, String surname, String nationality, Date dateOfBirth,
                    Date startDate, Date workPermitEndDate) {
        super(name, surname, dateOfBirth);
        this.nationality = nationality;
        this.startDate  = startDate;
        this.healthInspection = null;
        this.workPermitEndDate = workPermitEndDate;
    }
    /**
     * Constructor to create an {@code Employee} with specified details and health inspection records.
     *
     * @param name The name of the employee.
     * @param surname The surname of the employee.
     * @param dateOfBirth The date of birth of the employee.
     * @param nationality The nationality of the employee.
     * @param healthInspection A map containing health inspection records with dates and explanations.
     * @param workPermitEndDate The date when the employee's work permit ends.
     */
    public Employee(String name, String surname, Date dateOfBirth, String nationality,
                    HashMap<Date, String> healthInspection, Date workPermitEndDate) {
        super(name, surname, dateOfBirth);
        this.nationality = nationality;
        this.healthInspection = healthInspection;
        this.workPermitEndDate = workPermitEndDate;
        this.startDate  = new Date();
    }


    // Getters and setters


    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public HashMap<Date, String> getHealthInspection() {
        return healthInspection;
    }

    public void setHealthInspection(HashMap<Date, String> healthInspection) {
        this.healthInspection = healthInspection;
    }

    public Date getWorkPermitEndDate() {
        return workPermitEndDate;
    }

    public void setWorkPermitEndDate(Date workPermitEndDate) {
        this.workPermitEndDate = workPermitEndDate;
    }
    /**
     * Displays detailed information about the employee, including start date,
     * nationality, work permit end date, and health inspection records.
     */
    @Override
    public void getDetails(){
        StringBuilder details = new StringBuilder(super.toString());
        details.append("\nStart Date: ")
                .append(startDate != null ? dateFormat.format(startDate) : "N/A")
                .append("\nNationality: ").append(nationality != null ? nationality : "N/A")
                .append("\nWork Permit End Date: ")
                .append(workPermitEndDate != null ? dateFormat.format(workPermitEndDate) : "N/A")
                .append("\nHealth Inspections: ");

        if (healthInspection != null && !healthInspection.isEmpty()) {
            for (Date date : healthInspection.keySet()) {
                details.append("\n  - ")
                        .append(dateFormat.format(date))
                        .append(": ")
                        .append(healthInspection.get(date));
            }
        } else {
            details.append("No records.");
        }
        System.out.println(details);
    }
}
