package dryclean.security;

import javax.swing.*;
import java.io.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/**
 * The {@code IntegrityCheckThread} class is responsible for ensuring the integrity of
 * the serialized customer data file by verifying its MD5 hash.
 *
 * It runs as a separate thread to perform an integrity check when the application starts
 * and ensures that no tampering has occurred with the serialized data.
 * If tampering is detected, the application will display an error message to the user
 * via a pop-up and exit immediately.
 *
 *
 * @author Irem Ciloglu
 * @version 4.0
 */
public class IntegrityCheckThread extends Thread {

    private final String dataFile = "src/dryclean/security/customers.dat";

    private final String md5File = "src/dryclean/security/customers.md5";

    private final ArrayList<?> customers;

    /**
     * Constructs an {@code IntegrityCheckThread} with a list of customers.
     *
     * @param customers The list of customers to be serialized and verified.
     */
    public IntegrityCheckThread(ArrayList<?> customers) {
        this.customers = customers;
    }

    /**
     * Runs the integrity check when the thread is started.
     * <p>
     * If the serialized data's MD5 hash does not match the stored hash, the application
     * displays a pop-up error message and exits immediately.
     * </p>
     */
    @Override
    public void run() {
        try {
            // Check if the serialized file exists
            File serializedFile = new File(dataFile);
            if (!serializedFile.exists()) {
                System.out.println("Serialized file not found. Skipping MD5 check.");
                return;
            }

            // Calculate the current MD5 hash
            String currentHash = calculateMD5(serializedFile);

            // Read the saved MD5 hash
            String savedHash = readMD5();

            // Compare the hashes
            if (currentHash.equals(savedHash)) {
                System.out.println("Data integrity verified. No tampering detected.");
            } else {
                // Show a pop-up message and exit the application
                JOptionPane.showMessageDialog(
                        null,
                        "Data integrity compromised! The application will now exit.",
                        "Security Alert",
                        JOptionPane.ERROR_MESSAGE
                );
                System.exit(1); // Exit with an error code
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    null,
                    "Error during integrity check. The application will now exit.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            System.exit(1); // Exit with an error code
        }
    }

    /**
     * Serializes the list of customers to a file and generates its MD5 hash.
     * <p>
     * This method is typically called when the application is closing to save data
     * and generate a hash for integrity verification during the next startup.
     * </p>
     */
    public void saveDataAndHash() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(dataFile))) {
            // Serialize customer list
            oos.writeObject(customers);
            System.out.println("Customers serialized successfully.");

            // Generate MD5 and save it
            String md5Hash = calculateMD5(new File(dataFile));
            saveMD5(md5Hash);
        } catch (IOException | NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    /**
     * Calculates the MD5 hash of a given file.
     *
     * @param file The file to calculate the MD5 hash for.
     * @return The MD5 hash as a hexadecimal string.
     * @throws IOException If there is an issue reading the file.
     * @throws NoSuchAlgorithmException If the MD5 algorithm is not available.
     */
    private String calculateMD5(File file) throws IOException, NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        try (InputStream is = new FileInputStream(file)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = is.read(buffer)) != -1) {
                md.update(buffer, 0, bytesRead);
            }
        }

        // Convert byte array to hex string
        StringBuilder hexString = new StringBuilder();
        for (byte b : md.digest()) {
            hexString.append(String.format("%02x", b));
        }
        return hexString.toString();
    }

    /**
     * Saves the generated MD5 hash to a file.
     *
     * @param md5Hash The MD5 hash to save.
     */
    private void saveMD5(String md5Hash) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(md5File))) {
            writer.write(md5Hash);
            System.out.println("MD5 hash saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Reads the saved MD5 hash from the hash file.
     *
     * @return The saved MD5 hash as a string.
     * @throws IOException If there is an issue reading the file.
     */
    private String readMD5() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(md5File))) {
            return reader.readLine();
        }
    }
}
