package Users;

import menu.Items;
import menu.Menu;

public class Admin extends User {
    /**
     * Κατασκευαστής της κλάσης Admin.
     * Δημιουργεί έναν διαχειριστή με όνομα και κωδικό πρόσβασης.
     *
     * @param username Το όνομα χρήστη του διαχειριστή
     * @param password Ο κωδικός πρόσβασης του διαχειριστή
     */
    public Admin(String username, String password) {
        super(username, password); // Κλήση του κατασκευαστή της υπερκλάσης User
    }
    /**
     * Προσθέτει ένα αντικείμενο (προϊόν) στο μενού.
     *
     * @param item Το όνομα του προϊόντος
     * @param description Η περιγραφή του προϊόντος
     * @param category Η κατηγορία στην οποία ανήκει το προϊόν
     * @param Type Ο τύπος του προϊόντος (π.χ. φυσικό, ψηφιακό)
     * @param price Η τιμή του προϊόντος
     * @param quantity Η ποσότητα του προϊόντος που είναι διαθέσιμη
     */
    public void addItem(String item,String description,String category,String Type,double price,int quantity) {
        // Δημιουργία ενός νέου αντικειμένου τύπου Items με τα δεδομένα που δόθηκαν
        Items item1 = new Items(item,description,category,Type,price,quantity);
        // Προσθήκη του αντικειμένου στο μενού μέσω της μεθόδου Menu.addItem
        Menu.addItem(item1);

    }


}
