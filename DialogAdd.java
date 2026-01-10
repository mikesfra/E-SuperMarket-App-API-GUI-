package gui;
import menu.Items;
import menu.Menu;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 * Παράθυρο διαλόγου για την προσθήκη αντικειμένων στο μενού.
 * Περιλαμβάνει πεδία για τίτλο, περιγραφή, κατηγορία, υποκατηγορία, ποσότητα και τιμή.
 * Επίσης, έχει κουμπιά για την προσθήκη ή την ακύρωση της διαδικασίας.
 */
public class DialogAdd extends JDialog {
    private  boolean addflag=false;
    private final JMenuBar menu;
    private JTextField titlefield;
    private JTextField descriptionfield;
    private JTextField categoryfield;
    private JSpinner quantityfield;
    private JSpinner pricefield;
    private String epocategorie;
    private String title=null;
    private String description;
    private String category;
    private int quantity;
    private double price;
    /**
     * Κατασκευαστής για το παράθυρο διαλόγου, το οποίο εμφανίζεται πάνω από το γονικό παράθυρο.
     *
     * @param parent Το γονικό JFrame που καλεί το διάλογο.
     */
    public DialogAdd(JFrame parent) {

        super(parent, true);
        menu = new JMenuBar();
        JMenu File = new JMenu("Menu");
        JMenuItem New = new JMenuItem("PORTOKALIA");
        File.add(New);
        menu.add(File);
        this.setTitle("Dialog");
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setSize(250, 250);
        // Δημιουργία και προσθήκη των πεδίων εισαγωγής
        add(new JLabel("Title:"));
        add(titlefield = new JTextField(15));
        add(new JLabel("Description:"));
        add(descriptionfield = new JTextField(10));
        add(new JLabel("Category:"));
        // Κατηγορίες προϊόντων
        String[] categories={"Φρέσκα τρόφιμα","Κατεψυγμένα τρόφιμα","Προϊόντα ψυγείου","Αλλαντικά","Αλκοολούχα ποτά","Μη αλκοολούχα ποτά","Καθαριστικά για το σπίτι","Απορρυπαντικά ρούχων","Καλλυντικά","Προϊόντα στοματικής υγιεινής","Πάνες","Δημητριακά","Ζυμαρικά","Σνακ","Έλαια","Κονσέρβες","Χαρτικά"};
        JComboBox<String> combo = new JComboBox<>(categories);
        JComboBox<String> ecategory = new JComboBox<>();
        // Υποκατηγορίες ανά κατηγορία προϊόντος
        String[][] epocategories={
                {"Φρούτα", "Λαχανικά","Ψάρια","Κρέατα"},
                {"Κατεψυγμένα λαχανικά","Κατεψυγμένα κρέατα","Κατεψυγμένες πίτσες","Κατεψυγμένα γεύματα"},
                {"Τυριά","Γιαούρτια","Γάλα","Βούτυρο"},
                {"Ζαμπόν","Σαλάμι","Μπέικον"},
                {"Μπύρα","Κρασί","Ούζο","Τσίπουρο"},
                {"Χυμοί","Αναψυκτικά","Νερό","Ενεργειακά ποτά"},
                {"Καθαριστικά για το πάτωμα","Καθαριστικά για τα τζάμια","Καθαριστικά κουζίνας"},
                {"Σκόνες πλυντηρίου","Υγρά πλυντηρίου","Μαλακτικά"},
                {"Κρέμες προσώπου","Μακιγιάζ","Λοσιόν σώματος"},
                {"Οδοντόκρεμες","Οδοντόβουρτσες","Στοματικά διαλύματα"},
                {"Πάνες για μωρά","Πάνες ενηλίκων"},
                {"Νιφάδες καλαμποκιού","Μούσλι","Βρώμη"},
                {"Μακαρόνια","Κριθαράκι","Ταλιατέλες"},
                {"Πατατάκια","Κράκερς","Μπάρες δημητριακών"},
                {"Ελαιόλαδο","Ηλιέλαιο","Σογιέλαιο"},
                {"Κονσέρβες ψαριών","Κονσέρβες λαχανικών","Κονσέρβες φρούτων"},
                {"Χαρτί υγείας","Χαρτοπετσέτες","Χαρτομάντηλα"}


        };
        // Ρύθμιση του μεγέθους του combo box για την κατηγορία
        combo.setPreferredSize(new Dimension(100,25));
        add(combo);
        // Προσθήκη ActionListener για την επιλογή της κατηγορίας και ενημέρωση των υποκατηγοριών
        combo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selected = combo.getSelectedIndex();
                ecategory.removeAllItems();
                for(String s: epocategories[selected]){
                    ecategory.addItem(s);
                }
            }
        });
        add(new JLabel("epocategori"));
        ecategory.setPreferredSize(new Dimension(100,25));
        add(ecategory);
        // Πεδίο εισαγωγής για ποσότητα
        add(new JLabel("Quantity:"));
        add(quantityfield = new JSpinner(new SpinnerNumberModel(1,0,99999,1)));
        // Πεδίο εισαγωγής για τιμή
        add(new JLabel("Price:"));
        add(pricefield = new JSpinner(new SpinnerNumberModel(0.1,0,99999,0.01)));

        // Δημιουργία κουμπιού "Add"
        JButton addbutton = new JButton("Add");
        // Προσθήκη ακροατή για το κουμπί
        addbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Έλεγχος αν τα πεδία τίτλου και περιγραφής είναι συμπληρωμένα
                if (!titlefield.getText().isEmpty() && !descriptionfield.getText().isEmpty()&&ecategory.getSelectedItem()!=null) {
                    // Ανάθεση τιμών από τα πεδία
                    title = titlefield.getText();
                    description = descriptionfield.getText();
                    category = combo.getSelectedItem().toString();
                    epocategorie = ecategory.getSelectedItem().toString();
                    quantity = (int)quantityfield.getValue();
                    price = (double)(pricefield.getValue());
                    addflag = true;
                    // Κλείσιμο του παραθύρου διαλόγου
                    setVisible(false);
                }else{
                    // Ειδοποίηση σε περίπτωση που δεν συμπληρωθούν όλα τα πεδία
                    JOptionPane.showMessageDialog(null, "Tο Αντικείμενο δεν εγινε add", "Εισαγωγή Αντικειμένου", JOptionPane.INFORMATION_MESSAGE);
                    addflag = false;
                }


            }
        });
        // Κουμπί "Cancel" για την ακύρωση της διαδικασίας
        JButton cancelbutton = new JButton("Cancel");
        cancelbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addflag = false;
                setVisible(false);

            }
        });
        // Ρυθμίσεις εμφάνισης των κουμπιών
        addbutton.setHorizontalTextPosition(SwingConstants.CENTER);
        addbutton.setVerticalTextPosition(SwingConstants.BOTTOM);
        cancelbutton.setHorizontalTextPosition(SwingConstants.CENTER);
        cancelbutton.setVerticalTextPosition(SwingConstants.BOTTOM);
        // Προσθήκη των κουμπιών στο παράθυρο
        this.add(addbutton);
        this.add(cancelbutton);
        // Απενεργοποίηση της δυνατότητας μεγέθυνσης του παραθύρου
        this.setResizable(false);

    }
    /**
     * Επιστρέφει τον τίτλο του αντικειμένου.
     *
     * @return Ο τίτλος του αντικειμένου ως String.
     */
    public String getTitle() {
        return title;
    }
    /**
     * Επιστρέφει την περιγραφή του αντικειμένου.
     *
     * @return Η περιγραφή του αντικειμένου ως String.
     */
    public String getDescription() {
        return description;
    }
    /**
     * Επιστρέφει την κατηγορία του αντικειμένου.
     *
     * @return Η κατηγορία του αντικειμένου ως String.
     */
    public String getCategory() {
        return category;
    }
    /**
     * Επιστρέφει την υποκατηγορία του αντικειμένου.
     *
     * @return Η υποκατηγορία του αντικειμένου ως String.
     */
    public String getEpocategorie() {
        return epocategorie;
    }
    /**
     * Επιστρέφει την ποσότητα του αντικειμένου.
     *
     * @return Η ποσότητα του αντικειμένου ως int.
     */
    public int getQuantity() {
        return quantity;
    }
    /**
     * Επιστρέφει την τιμή του αντικειμένου.
     *
     * @return Η τιμή του αντικειμένου ως double.
     */
    public double getPrice() {
        return price;
    }
    public boolean getAddflag() { return addflag; }

}