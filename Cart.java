package Users;

import menu.Items;

import java.util.HashMap;
/**
 * Η κλάση Cart αναπαριστά το καλάθι του πελάτη, το οποίο αποθηκεύει προϊόντα (αντικείμενα της κλάσης Items)
 * και τις ποσότητες τους.
 * Παρέχει λειτουργίες για προσθήκη αντικειμένων, εμφάνιση αντικειμένων, υπολογισμό συνολικού κόστους κλπ.
 */
public class Cart {
    // Ιδιότητα που αποθηκεύει τα προϊόντα και τις ποσότητες τους
    private HashMap<Items,Integer> space = new HashMap<>();
    // Κατασκευαστής της κλάσης Cart
    public Cart(){

    }
    /**
     * Προσθέτει ένα αντικείμενο στο καλάθι με τη συγκεκριμένη ποσότητα.
     *
     * @param item Το αντικείμενο που προστίθεται στο καλάθι
     * @param howmuch Η ποσότητα του αντικειμένου που προστίθεται
     * @return Επιστρέφει true αν το αντικείμενο προστέθηκε επιτυχώς, false αν το αντικείμενο είναι null
     */
    public boolean addItem(Items item,int howmuch) {
        if (item==null) { // Αν το αντικείμενο είναι null, δεν προστίθεται στο καλάθι
            return false;
        }
        space.put(item,howmuch);  // Προσθήκη του αντικειμένου στο καλάθι με την αντίστοιχη ποσότητα
        return true;
    }
    /**
     * Εμφανίζει όλα τα αντικείμενα που βρίσκονται στο καλάθι.
     *
     * @return
     */
    public String seeItems(){
        String s="";
        for(Items item:space.keySet()){
            s+=item.ItemToStringForGuiCustomer()+space.get(item)+"@"; // Εμφάνιση κάθε αντικειμένου
        }
        return s;
    }
    /**
     * Υπολογίζει και επιστρέφει το συνολικό κόστος των προϊόντων στο καλάθι.
     *
     * @return Το συνολικό κόστος
     */
    public double calculateTotalCost(){
        double total=0;
        for(Items item:space.keySet()){
            // Προσθήκη του κόστους του κάθε αντικειμένου πολλαπλασιασμένου με την ποσότητα
            total=total+(item.getItemPrice()*space.get(item));

        }
        return total;
    }
    /**
     * Αντικαθιστά τη μέθοδο toString για να επιστρέψει μια αναπαράσταση της λίστας αντικειμένων στο καλάθι.
     * Στην περίπτωση αυτή, επιστρέφει μια αλφαριθμητική αναπαράσταση των αντικειμένων στο καλάθι.
     *
     * @return Μια αλφαριθμητική αναπαράσταση του καλαθιού
     */
    public String toString(){
        String s="";
        for(Items item:space.keySet()){
            {
                s+=item.toString()+",Ποσότητα:"+space.get(item)+"\n"; // Προσθήκη της αναπαράστασης του κάθε αντικειμένου
            }
        }
        return s ;
    }
    /**
     * Επιστρέφει μια αντίγραφο του HashMap που αποθηκεύει τα αντικείμενα και τις ποσότητες στο καλάθι.
     *
     * @return Ένα αντίγραφο του HashMap των αντικειμένων και ποσότητων
     */
    public HashMap<Items,Integer> getSpace() {
        HashMap<Items,Integer> items = new HashMap<>(space); // Δημιουργία αντιγράφου του καλάθου

        return items;
    }
    /**
     * Θέτει το HashMap των αντικειμένων και των ποσοτήτων στο καλάθι.
     *
     * @param space Το νέο HashMap που θα αντικαταστήσει το παλιό καλάθι
     */
    public void setSpace( HashMap<Items,Integer> space) {
        this.space = space; // Ενημέρωση του καλάθι με το νέο HashMap
    }
    /**
     * Δημιουργεί μια αντιγραφή του καλαθιού.
     *
     * @param cart Το καλάθι από το οποίο θα αντιγραφούν τα αντικείμενα
     */
    public void copy(Cart cart){
        this.setSpace(cart.getSpace()); // Αντιγραφή του HashMap από το άλλο καλάθι
    }
    /**
     * Καθαρίζει το καλάθι, αφαιρώντας όλα τα αντικείμενα και τις ποσότητες τους.
     */
    public void resetCart(){
        space.clear(); // Αφαίρεση όλων των αντικειμένων από το καλάθι
    }
    /**
     * Επιστρέφει το HashMap με τα αντικείμενα και τις ποσότητες τους στο καλάθι.
     *
     * @return Το HashMap που περιέχει τα αντικείμενα και τις ποσότητες τους
     */
    public HashMap<Items,Integer> getList(){
        return space; // Επιστρέφει το HashMap με τα αντικείμενα και τις ποσότητες τους
    }
    public String CartToFileForCart(){
        String s="";
        for(Items item:space.keySet()){
            s+=item.ItemToFile()+"Ποσότητα: "+space.get(item)+"\n";
        }
        return s;
    }
    public String CartToFileForHistory(){
        String s="";
        for(Items item:space.keySet()){
            s+=item.toStringForFile()+"Ποσότητα: "+space.get(item)+"\n";
        }
        return s;
    }
    public void change(String itemname,int howmuch){
        for(Items item:space.keySet()){
            if(itemname.equals(item.getItemName())){
                if(howmuch>0){
                    space.put(item,howmuch);
                }
                else{
                    space.remove(item);
                }

            }
        }
    }

}


