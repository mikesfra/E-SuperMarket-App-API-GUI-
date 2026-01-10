package api;

/**
 * Η κλάση LoginCustomer αντιπροσωπεύει έναν πελάτη με τα στοιχεία σύνδεσης του
 * και τα προσωπικά του στοιχεία.
 */
public class LoginCustomer {
    private String firstname;
    private String password;
    private String lastName;

    /**
     * Δημιουργεί ένα αντικείμενο LoginCustomer με τα δεδομένα που παρέχονται.
     *
     * @param password  Ο κωδικός πρόσβασης του πελάτη.
     * @param firstname Το όνομα του πελάτη.
     * @param lastName  Το επώνυμο του πελάτη.
     */
    public LoginCustomer( String password,String firstname, String lastName) {
        this.firstname = firstname;
        this.password = password;
        this.lastName = lastName;
    }

    /**
     * Επιστρέφει το όνομα του πελάτη.
     *
     * @return Το όνομα του πελάτη.
     */
    public String getFirstName() {
        return firstname;
    }

    /**
     * Επιστρέφει τον κωδικό πρόσβασης του πελάτη.
     *
     * @return Ο κωδικός πρόσβασης του πελάτη.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Επιστρέφει το επώνυμο του πελάτη.
     *
     * @return Το επώνυμο του πελάτη.
     */
    public String getLastName() {
        return lastName;
    }
}
