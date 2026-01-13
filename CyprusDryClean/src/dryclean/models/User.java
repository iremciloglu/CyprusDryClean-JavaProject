package dryclean.models;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Abstract base class representing a user in the system.
 * Used as a base for Customer and Employee classes.
 *
 *  * @author Irem Ciloglu
 *  * @version 2.0
 */
public abstract class User {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    private static int idCounter = 1; // Static counter for unique IDs
    private final int id;
    private String name;
    private String surname;
    private Date dateOfBirth;

    /**
     * Default constructor that assigns a unique ID.
     */
    public User() {
        this.id = idCounter++;
    }

    /**
     * Constructor initializing the user's name and surname with an auto-generated ID.
     *
     * @param name    The name of the user.
     * @param surname The surname of the user.
     */
    public User(String name, String surname) {
        this.id = idCounter++;
        this.name = name;
        this.surname = surname;
    }

    /**
     * Constructor initializing the user's name, surname, and date of birth with an auto-generated ID.
     *
     * @param name        The name of the user.
     * @param surname     The surname of the user.
     * @param dateOfBirth The date of birth of the user.
     */
    public User(String name, String surname, Date dateOfBirth) {
        this.id = idCounter++;
        this.name = name;
        this.surname = surname;
        this.dateOfBirth = dateOfBirth;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    /**
     * Abstract method to be implemented by subclasses to provide specific user details.
     *
     */
    public abstract void getDetails();

    /**
     * Returns a string representation of the user, including ID, name, surname, and date of birth.
     *
     * @return A formatted string representing the user's details.
     */
    @Override
    public String toString() {
        return "ID: " + id + "\nName: " + name + "\nSurname: " + surname + "\nDate of Birth: " +
                (dateOfBirth != null ? dateFormat.format(dateOfBirth) : "N/A");
    }
}
