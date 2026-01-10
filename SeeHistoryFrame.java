package gui;

import Users.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
/**
 * Παράθυρο για την προβολή του ιστορικού παραγγελιών ενός πελάτη.
 * Εμφανίζει τις προηγούμενες παραγγελίες του πελάτη μαζί με τα συνολικά κόστη.
 */
public class SeeHistoryFrame extends JFrame {

    String cart;
    /**
     * Δημιουργεί το παράθυρο προβολής του ιστορικού παραγγελιών.
     *
     * @param customer Ο πελάτης του οποίου το ιστορικό προβάλλεται.
     * @param parent   Το κύριο παράθυρο που άνοιξε το SeeHistoryFrame.
     */
    public SeeHistoryFrame(Customer customer,Frame parent) {

        double price=0;// Συνολική αξία όλων των παραγγελιών
        double tempprice;
        setTitle("SeeCart");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 500);
        setLayout(new BorderLayout());
        // Δημιουργία πίνακα για την εμφάνιση των παραγγελιών
        JTable table = new JTable();
        JPanel menupanel = new JPanel();
        menupanel.setLayout(new BorderLayout());
        JPanel bottompanel = new JPanel();
        JScrollPane scrollPane = new JScrollPane(table);
        JLabel pricelabel = new JLabel();
        // Ορισμός στηλών του πίνακα
        String[] columnNames = {"Τίτλος", "Περιγραφή", "Κατηγορία", "Υποκατηγορία", "Τιμή","Ποσότητα Αντικειμένων","Συνολική Αξία"};
        JButton cancel = new JButton("cancel");
        /**
         * Επιστρέφει στο προηγούμενο παράθυρο και κλείνει το τρέχον παράθυρο.
         */
        cancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                parent.setVisible(true);
                dispose();
            }
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                parent.setVisible(true);

            }
        });
        // Δημιουργία και ρύθμιση μοντέλου για τον πίνακα
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        table.setModel(model);
        table.setEnabled(false);
        table.getTableHeader().setReorderingAllowed(false);
        // Φόρτωση δεδομένων ιστορικού από τον πελάτη
        cart=customer.seeHistory();
        if(cart != null &&!cart.equals("")){
            String []items ;
            String [] item=new String[7];
            items=cart.split("@");
            for(int i=0;i<items.length;i=i+6){
                tempprice=0;
                for(int j=0;j<7;j++){
                    if(j==6){
                        tempprice+=Double.parseDouble(item[5])*Double.parseDouble(item[4]);
                        item[j] = String.format("%.2f",tempprice);
                        price+=tempprice;
                    }
                    else if(j==4){
                        item[j]=String.format("%.2f",Double.parseDouble(items[j+i]));
                    }
                    else{
                        item[j] = items[j + i];
                    }
                }
                model.addRow(item);
                table.setModel(model);
                menupanel.add(scrollPane, BorderLayout.CENTER);
            }
        }
        // Προσθήκη πίνακα στο panel
        menupanel.add(scrollPane);
        // Εμφάνιση της συνολικής αξίας όλων των παραγγελιών
        pricelabel.setText("Η συνολική αξία είναι: "+String.format("%.2f",price));
        bottompanel.add(pricelabel);
        bottompanel.add(cancel);
        add(bottompanel, BorderLayout.SOUTH);

        add(menupanel,BorderLayout.CENTER);
        setVisible(true);
    }
}
