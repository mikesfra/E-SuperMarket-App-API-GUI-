package Users;

/**
 * Η κλάση User είναι μια αφηρημένη κλάση που λειτουργεί ως βάση (superclass) για διαφορετικούς τύπους χρηστών.
 * Παρέχει κοινά χαρακτηριστικά και λειτουργίες, όπως το username, το password και τη δυνατότητα αναζήτησης αντικειμένων.
 */
public abstract class User {
    // Προστατευμένα (protected) πεδία για το όνομα χρήστη και τον κωδικό πρόσβασης.
    // Το "protected" επιτρέπει την πρόσβαση σε αυτά τα πεδία από τις υποκλάσεις.
    protected String username;
    protected String password;
    /**
     * Κατασκευαστής για την αρχικοποίηση των πεδίων username και password κατά τη δημιουργία του αντικειμένου.
     *
     * @param username Το όνομα χρήστη
     * @param password Ο κωδικός πρόσβασης
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }




}
