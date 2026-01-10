package Users;

import menu.Items;
import menu.Menu;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Η κλάση Customer αναπαριστά έναν πελάτη, ο οποίος κληρονομεί από την κλάση User.
 * Διαθέτει ιδιότητες όπως το καλάθι, το ιστορικό αγορών, καθώς και λειτουργίες
 * για προσθήκη στο καλάθι, ολοκλήρωση παραγγελίας και εμφάνιση ιστορικού.
 */
public class Customer extends User {

    //Το επώνυμο του πελάτη.
    private String lastname;

    // Το όνομα του πελάτη.
    private String firstname;

    // Το καλάθι του πελάτη.
    private Cart cart = new Cart();

    // Το ιστορικό αγορών του πελάτη.
    private History history = new History();

    /**
     * Κατασκευαστής της κλάσης Customer.
     * Αρχικοποιεί τις ιδιότητες του πελάτη (όνομα, επώνυμο, καλάθι, ιστορικό).
     *
     * @param username  Το όνομα χρήστη.
     * @param password  Ο κωδικός χρήστη.
     * @param firstname Το μικρό όνομα του πελάτη.
     * @param lastname  Το επώνυμο του πελάτη.
     * @param cart      Το καλάθι του πελάτη.
     * @param history   Το ιστορικό του πελάτη.
     */
    public Customer(String username, String password, String firstname, String lastname, Cart cart, History history) {
        super(username, password); // Κλήση του κατασκευαστή της υπερκλάσης User.
        this.lastname = lastname;
        this.firstname = firstname;
        this.cart = cart;
        this.history = history;
    }

    /**
     * Προσθέτει ένα αντικείμενο στο καλάθι του πελάτη.
     *
     * @param item    Το όνομα του προϊόντος.
     * @param howmuch Η ποσότητα του προϊόντος.
     */
    public void addCart(String item, int howmuch) {
        cart.addItem(Menu.getItem(item, howmuch), howmuch); // Προσθήκη αντικειμένου στο καλάθι.
    }

    /**
     * Επιστρέφει μια αναπαράσταση των αντικειμένων που βρίσκονται στο καλάθι του πελάτη.
     *
     * @return Συμβολοσειρά που περιέχει όλα τα αντικείμενα του καλαθιού.
     */
    public String seeCart() {
        return cart.seeItems();
    }

    /**
     * Ολοκληρώνει την παραγγελία του πελάτη.
     * Μεταφέρει το καλάθι στο ιστορικό, ενημερώνει τη λίστα "hot" του μενού,
     * και καθαρίζει το καλάθι.
     */
    public void FinishOrder() {
        Cart cart2 = new Cart(); // Δημιουργία νέου καλαθιού ως αντίγραφο.
        cart2.copy(cart); // Αντιγραφή περιεχομένων από το υπάρχον καλάθι.

        for (Items item : cart.getList().keySet()) {
            Menu.addHot(item); // Προσθήκη προϊόντων στη λίστα "hot".
        }

        history.addHistoryAndSeeCart(cart2); // Προσθήκη στο ιστορικό.
        cart.resetCart(); // Εκκαθάριση του καλαθιού.
    }

    /**
     * Υπολογίζει και επιστρέφει το συνολικό κόστος των αντικειμένων στο καλάθι.
     *
     * @return Το συνολικό κόστος των αντικειμένων στο καλάθι.
     */
    public double seeTotalCost() {
        return cart.calculateTotalCost();
    }

    /**
     * Επιστρέφει το ιστορικό παραγγελιών του πελάτη σε μορφή συμβολοσειράς.
     *
     * @return Συμβολοσειρά που περιέχει το ιστορικό παραγγελιών.
     */
    public String seeHistory() {
        return history.seeHistory();
    }

    /**
     * Αποθηκεύει το ιστορικό και το περιεχόμενο του καλαθιού σε αρχεία.
     * Τα δεδομένα αποθηκεύονται με το όνομα χρήστη του πελάτη.
     */
    public void Quit() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(username + "file.txt"))) {
            // Εγγραφή του ιστορικού στο αρχείο.
            for (Cart cart1 : history.getHistoryList()) {
                bw.write(cart1.CartToFileForHistory());
                bw.write("//newcart//\n");
            }

            // Εγγραφή του καλαθιού στο αρχείο.
            bw.write("//start//\n");
            bw.write(cart.CartToFileForCart());

        } catch (IOException e) {
            System.out.println("Δεν άνοιξε το αρχείο του πελάτη.");
        }
        Menu.HottoFile();
    }

    /**
     * Αλλάζει την ποσότητα ενός αντικειμένου στο καλάθι του πελάτη.
     *
     * @param itemname Το όνομα του αντικειμένου.
     * @param howmuch  Η νέα ποσότητα του αντικειμένου.
     */
    public void changeCart(String itemname, int howmuch) {
        cart.change(itemname, howmuch);
    }
}
