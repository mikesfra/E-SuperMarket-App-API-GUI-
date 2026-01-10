package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

import menu.Menu;
/**
 * Δημιουργεί έναν διάλογο επεξεργασίας αντικειμένων με πεδία για τίτλο, περιγραφή, κατηγορία, ποσότητα και τιμή.
 * Ο διάλογος επιτρέπει στον χρήστη να κάνει αλλαγές στις λεπτομέρειες ενός αντικειμένου.
 */
public class DialogEdit extends JDialog {
    private final JMenuBar menu;
    private JTextField titlefield;
    private JTextField descriptionfield;
    private JTextField categoryfield;
    private JSpinner quantityfield;
    private JSpinner pricefield;
    private String epocategorie;
    private String title;
    private String description;
    private String category;
    private int quantity;
    private double price;
    /**
     * Κατασκευαστής της κλάσης DialogEdit.
     *
     * @param parent            Το κύριο παράθυρο (JFrame) στο οποίο ανήκει ο διάλογος.
     * @param starttitle        Ο αρχικός τίτλος του αντικειμένου.
     * @param startdescription  Η αρχική περιγραφή του αντικειμένου.
     * @param startcategory     Η αρχική κατηγορία του αντικειμένου.
     * @param startepocategorie Η αρχική εποχιακή κατηγορία του αντικειμένου.
     * @param startprice        Η αρχική τιμή του αντικειμένου ως String.
     * @param startquantity     Η αρχική ποσότητα του αντικειμένου ως String.
     */
    public DialogEdit(JFrame parent, String starttitle, String startdescription, String startcategory, String startepocategorie, String startprice, String startquantity) {

        super(parent, true);
        // Δημιουργία γραμμής μενού
        menu = new JMenuBar();
        JMenu File = new JMenu("Menu");
        JMenuItem New = new JMenuItem("PORTOKALIA");
        File.add(New);
        menu.add(File);
        // Ρυθμίσεις παραθύρου
        this.setTitle("Dialog");
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setSize(250, 250);
        // Προσθήκη πεδίων και ετικετών
        add(new JLabel("Title:"));

        add(titlefield = new JTextField(starttitle, 15));
        add(new JLabel("Description:"));
        add(descriptionfield = new JTextField(startdescription, 10));
        add(new JLabel("Category:"));
        //Κατηγορίες Προίοντων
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
        combo.setPreferredSize(new Dimension(100,25));
        add(combo);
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
        add(new JLabel("Quantity:"));
        add(quantityfield = new JSpinner(new SpinnerNumberModel(Integer.parseInt(startquantity),0,99999,1)));
        add(new JLabel("Price:"));
        add(pricefield = new JSpinner(new SpinnerNumberModel(Double.parseDouble(startprice),0,99999,0.01)));
        // Δημιουργία κουμπιών
        JButton addbutton = new JButton("Edit");
        addbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!titlefield.getText().isEmpty() && !descriptionfield.getText().isEmpty()&&ecategory.getSelectedItem()!=null) {
                    title = titlefield.getText();
                    description = descriptionfield.getText();
                    category = combo.getSelectedItem().toString();
                    epocategorie = ecategory.getSelectedItem().toString();
                    quantity = (int)(quantityfield.getValue());
                    price = (double)(pricefield.getValue());
                    // Κλήση της μεθόδου αλλαγής από το μενού
                    Menu.change(starttitle, title, description, category, epocategorie, price, quantity);
                    dispose();
                }
                else{
                    JOptionPane.showMessageDialog(null, "Error", "Μη επιτρεπτα στιχια", JOptionPane.INFORMATION_MESSAGE);
                }


            }
        });
        JButton cancelbutton = new JButton("Cancel");
        cancelbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        addbutton.setHorizontalTextPosition(SwingConstants.CENTER);
        addbutton.setVerticalTextPosition(SwingConstants.BOTTOM);
        cancelbutton.setHorizontalTextPosition(SwingConstants.CENTER);
        cancelbutton.setVerticalTextPosition(SwingConstants.BOTTOM);
        // Προσθήκη κουμπιών στο παράθυρο
        this.add(addbutton);
        this.add(cancelbutton);
        this.setResizable(false);

    }
    /**
     * Επιστρέφει τον τίτλο που επεξεργάστηκε ο χρήστης.
     *
     * @return Ο επεξεργασμένος τίτλος.
     */
    public String getTitle() {
        return title;
    }
    /**
     * Επιστρέφει την περιγραφή που επεξεργάστηκε ο χρήστης.
     *
     * @return Η επεξεργασμένη περιγραφή.
     */
    public String getDescription() {
        return description;
    }
    /**
     * Επιστρέφει την κατηγορία που επεξεργάστηκε ο χρήστης.
     *
     * @return Η επεξεργασμένη κατηγορία.
     */
    public String getCategory() {
        return category;
    }
    /**
     * Επιστρέφει την εποχιακή κατηγορία που επεξεργάστηκε ο χρήστης.
     *
     * @return Η επεξεργασμένη εποχιακή κατηγορία.
     */
    public String getEpocategorie() {
        return epocategorie;
    }
    /**
     * Επιστρέφει την ποσότητα που επεξεργάστηκε ο χρήστης.
     *
     * @return Η επεξεργασμένη ποσότητα.
     */
    public int getQuantity() {
        return quantity;
    }
    /**
     * Επιστρέφει την τιμή που επεξεργάστηκε ο χρήστης.
     *
     * @return Η επεξεργασμένη τιμή.
     */
    public double getPrice() {
        return price;
    }
}
