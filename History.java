package Users;

import java.util.ArrayList;

/**
 * Η κλάση History διαχειρίζεται το ιστορικό των αγορών ή παραγγελιών ενός χρήστη.
 * Αποθηκεύει αντικείμενα τύπου Cart, προσφέρει δυνατότητα προσθήκης νέων παραγγελιών,
 * προβολής του ιστορικού και εκτύπωσής του.
 */
public class History {

    /**
     * Λίστα που αποθηκεύει αντικείμενα τύπου {@link Cart}.
     * Κάθε αντικείμενο αναπαριστά μια παραγγελία του χρήστη.
     */
    private ArrayList<Cart> history = new ArrayList<>();

    /**
     * Κατασκευαστής χωρίς ορίσματα για τη δημιουργία ενός νέου αντικειμένου History.
     * Αρχικοποιεί τη λίστα `history` ως κενή.
     */
    public History() {}

    /**
     * Προσθέτει ένα αντικείμενο {@link Cart} στο ιστορικό και εκτυπώνει το αντικείμενο.
     *
     * @param cart Το αντικείμενο {@link Cart} που αναπαριστά την παραγγελία
     *             και θα προστεθεί στο ιστορικό.
     */
    public void addHistoryAndSeeCart(Cart cart) {
        System.out.println(cart); // Εκτύπωση του αντικειμένου Cart
        history.add(cart);       // Προσθήκη του αντικειμένου στη λίστα
    }

    /**
     * Επιστρέφει το ιστορικό όλων των παραγγελιών ως μία συμβολοσειρά.
     * Συμπεριλαμβάνει τα περιεχόμενα (μέσω της μεθόδου seeItems()) όλων των αντικειμένων {@link Cart}.
     *
     * @return Συμβολοσειρά που περιέχει τα στοιχεία όλων των παραγγελιών.
     */
    public String seeHistory() {
        String output = ""; // Αρχικοποίηση εξόδου
        for (Cart cart : history) {
            output += cart.seeItems(); // Συγκέντρωση των στοιχείων από κάθε Cart
            System.out.println(output); // Ενδιάμεση εκτύπωση
        }
        return output; // Επιστροφή της τελικής συμβολοσειράς
    }

    /**
     * Εκτυπώνει τα περιεχόμενα όλων των αντικειμένων {@link Cart} του ιστορικού στη γραμμή εντολών.
     */
    public void getHistory() {
        for (Cart cart : history) {
            System.out.println(cart); // Εκτύπωση κάθε αντικειμένου Cart
        }
    }

    /**
     * Επιστρέφει τη λίστα ιστορικού {@link ArrayList} που περιέχει όλα τα αντικείμενα τύπου {@link Cart}.
     *
     * @return Λίστα {@link ArrayList} με τα αντικείμενα παραγγελιών.
     */
    public ArrayList<Cart> getHistoryList() {
        return history;
    }

    /**
     * Προσθέτει ένα αντικείμενο τύπου {@link Cart} στο ιστορικό .
     *
     * @param cart Το αντικείμενο τύπου {@link Cart} που θα προστεθεί στο ιστορικό.
     */
    public void addHistory(Cart cart) {
        history.add(cart); // Προσθήκη αντικειμένου στη λίστα ιστορικού
    }
}
