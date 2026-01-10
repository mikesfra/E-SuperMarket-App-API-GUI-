package menu;

import java.util.Scanner;
/**
 * Η κλάση `Items` αναπαριστά τα προϊόντα στο μενού με τα χαρακτηριστικά τους.
 * Κάθε αντικείμενο αυτής της κλάσης περιέχει πληροφορίες για το όνομα, την τιμή, την περιγραφή, την ποσότητα, την κατηγορία,
 * τον τύπο του προϊόντος και αν είναι εκτός αποθέματος.
 */
public class Items{
    private static int itemcodecounter=0;
    private int itemcode=0;
    private int hot;
    private String itemName; // Όνομα του προϊόντος
    private double itemPrice; // Τιμή του προϊόντος
    private String itemDescription;  // Περιγραφή του προϊόντος
    private int itemQuantity; // Ποσότητα του προϊόντος
    private String itemCategory; // Κατηγορία του προϊόντος
    private String itemType;  // Τύπος του προϊόντος (π.χ. "Φρέσκο", "Κατεψυγμένο")
    private boolean isZero; // Αν το προϊόν είναι εκτός αποθέματος
    /**
     * Κατασκευαστής της κλάσης `Items` που αρχικοποιεί όλα τα πεδία του αντικειμένου με τις δοθείσες τιμές.
     * Αν η ποσότητα είναι 0, το πεδίο `isZero` τίθεται σε `true`.
     *
     * @param itemName Το όνομα του προϊόντος.
     * @param itemDescription Η περιγραφή του προϊόντος.
     * @param itemCategory Η κατηγορία του προϊόντος.
     * @param itemType Ο τύπος του προϊόντος.
     * @param itemPrice Η τιμή του προϊόντος.
     * @param itemQuantity Η ποσότητα του προϊόντος.
     */
    public Items(String itemName,String itemDescription , String itemCategory,String itemType, double itemPrice, int itemQuantity){
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.itemDescription = itemDescription;
        this.itemQuantity = itemQuantity;
        this.itemCategory = itemCategory;
        this.itemType = itemType;
        // Αν η ποσότητα είναι μηδέν, το προϊόν θεωρείται ότι είναι εκτός αποθέματος
        if(itemQuantity==0){
            isZero=true;
        }
        itemcode=++itemcodecounter;
    }
    /**
     * Επιστρέφει το όνομα του προϊόντος.
     *
     * @return Το όνομα του προϊόντος.
     */
    public String getItemName() {
        return itemName;
    }
    /**
     * Επιστρέφει την τιμή του προϊόντος.
     *
     * @return Την τιμή του προϊόντος.
     */
    public double getItemPrice() {
        return itemPrice;
    }
    /**
     * Επιστρέφει την περιγραφή του προϊόντος.
     *
     * @return Την περιγραφή του προϊόντος.
     */
    public String getItemDescription() {
        return itemDescription;
    }
    /**
     * Επιστρέφει την ποσότητα του προϊόντος.
     *
     * @return Την ποσότητα του προϊόντος.
     */
    public int getItemQuantity() {
        return itemQuantity;
    }
    /**
     * Ορίζει την ποσότητα του προϊόντος.
     *
     * @param itemQuantity Η νέα ποσότητα του προϊόντος.
     */
    public void setItemQuantity(int itemQuantity) {
        this.itemQuantity = itemQuantity;
    }
    /**
     * Επιστρέφει την κατηγορία του προϊόντος.
     *
     * @return Την κατηγορία του προϊόντος.
     */
    public String getItemCategory() {
        return itemCategory;
    }
    /**
     * Επιστρέφει τον τύπο του προϊόντος.
     *
     * @return Τον τύπο του προϊόντος.
     */
    public String getItemType() {
        return itemType;
    }
    /**
     * Ορίζει την τιμή της μεταβλητής `isZero`, η οποία υποδεικνύει αν το προϊόν είναι εκτός αποθέματος.
     *
     * @param isZero Η νέα τιμή για την μεταβλητή `isZero` (αν το προϊόν είναι εκτός αποθέματος ή όχι).
     */
    public void setIsZero(boolean isZero) {
        this.isZero = isZero;
    }
    /**
     * Επιστρέφει αν το προϊόν είναι εκτός αποθέματος (η ποσότητα είναι 0).
     *
     * @return Αν το προϊόν είναι εκτός αποθέματος, επιστρέφει `true`, διαφορετικά `false`.
     */
    public boolean getIsZero(){
        return isZero;
    }
    public void setHot(int hot){
        this.hot=hot;
    }
    public int getHot(){
        return hot;
    }

    public String toString(){
        String s;
        s=(itemName +","
                +itemDescription+","
                +itemPrice+ ","
                +itemCategory +","
                +itemType );
        return s;
    }
    /**
     * Αυτή η μέθοδος επιτρέπει την αλλαγή των χαρακτηριστικών του προϊόντος από τον admin μέσω του GUI (ή της κονσόλας).
     * Ο χρήστης μπορεί να τροποποιήσει το όνομα, την περιγραφή, την κατηγορία, τον τύπο, την τιμή και την ποσότητα του προϊόντος.
     * Η διαδικασία συνεχίζεται μέχρι ο χρήστης να επιλέξει "quit".
     */
    //sto gui tha alaksei
    public void changeItem(String newname,String newdec,String newcat,String newepocat,double newprice,int newquantity){
        itemName=newname;
        itemDescription=newdec;
        itemCategory=newcat;
        itemType=newepocat;
        itemPrice=newprice;
        itemQuantity=newquantity;
        if(itemQuantity==0){
            isZero=true;
        }
        else{
            isZero=false;
        }








    }
    public String ItemToFile(){
        String s="";
        s=("Κοδικως :"+itemcode +"\n");
        return s;

    }
    public String toStringForFile() {
        String s = "";
        s = ("Τίτλος: " + itemName + "\n" +
                "Περιγραφή: " + itemDescription + "\n" +
                "Τιμή: " + itemPrice + "\n" +
                "Κατηγορία: " + itemCategory + "\n" +
                "Υποκατηγορία: " + itemType + "\n");
        return s;
    }
    public String ItemToStringForGuiAdmin(){
        String s="";
        s=itemName+"@"+itemDescription+"@"+itemCategory+"@"+itemType+"@"+itemPrice+"@"+itemQuantity+"@";

        return s;
    }
    public String ItemToStringForGuiCustomer(){
        String s="";
        s=itemName+"@"+itemDescription+"@"+itemCategory+"@"+itemType+"@"+itemPrice+"@";

        return s;
    }
    public int getItemcode(){
        return itemcode;
    }



}