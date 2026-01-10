package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Δημιουργεί έναν διάλογο για την προσθήκη ή αφαίρεση αντικειμένων στο/από το καλάθι.
 * Παρέχει τη δυνατότητα στον χρήστη να επιλέξει ποσότητα ή αντικείμενο μέσω ενός spinner.
 */
public class AddCartDialog extends JDialog {
    private int value;

    /**
     * Κατασκευαστής της κλάσης AddCartDialog.
     *
     * @param frame   Το κύριο παράθυρο (Frame) στο οποίο ανήκει ο διάλογος.
     * @param title   Ο τίτλος του αντικειμένου που σχετίζεται με τη λειτουργία (π.χ. όνομα προϊόντος).
     * @param value1  Η αρχική τιμή που θα εμφανίζεται στο spinner.
     * @param min     Η ελάχιστη τιμή που μπορεί να επιλεγεί.
     * @param max     Η μέγιστη τιμή που μπορεί να επιλεγεί.
     * @param step    Το βήμα αύξησης ή μείωσης της τιμής στο spinner.
     * @param inorout Αν η τιμή είναι true, σημαίνει ότι γίνεται προσθήκη στο καλάθι. Αν είναι false, γίνεται αφαίρεση.
     */
    public AddCartDialog(Frame frame,String title,int value1,int min, int max,int step,boolean inorout) {
        super(frame,true);
        JLabel label = new JLabel();
        setTitle("Πρόσθηκη "+title+" Στο Καλάθι");
        // Μηνυμα ανάλογα με τον τίτλο και τη λειτουργία (προσθήκη ή αφαίρεση)
        if(title.contains("kg")&&inorout){
            label.setText("Πόσα Κιλά Θέλεις");
        }
        else if(inorout){
            label.setText("Πόσα Τεμάχια Θέλεις");
        }
        else {
            label.setText("Ποιό Αντικείμενο Θέλεις να αφαιρέσεις");
        }
        // Δημιουργία του spinner με βάση τις παραμέτρους
        SpinnerModel model = new SpinnerNumberModel(value1,min,max,step);
        JSpinner spinner = new JSpinner(model);
        // Ρύθμιση διάταξης και μεγέθους παραθύρου
        setLayout(new FlowLayout());
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(200,200);
        // Δημιουργία και προσθήκη κουμπιών
        JButton addButton = new JButton("add");
        JButton cancelButton = new JButton("cancel");
        // Λειτουργία του κουμπιού προσθήκης
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                value=(int)spinner.getValue();
                dispose();


            }
        });
        // Λειτουργία του κουμπιού ακύρωσης
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                value=0;
                dispose();
            }
        });
        // Προσθήκη των στοιχείων στο παράθυρο
        add(label);
        add(spinner);
        add(addButton);
        add(cancelButton);
    }
    /**
     * Επιστρέφει την τιμή που επέλεξε ο χρήστης στο spinner.
     *
     * @return Η τιμή που επέλεξε ο χρήστης ή 0 αν ακυρώθηκε η ενέργεια.
     */
    public int getValue() {
        return value;
    }
}
