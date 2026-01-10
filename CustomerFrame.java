// αφτο
package gui;

import Users.Customer;
import menu.Items;
import menu.Menu;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
/**
 * Η κλάση CustomerFrame είναι υπεύθυνη για την εμφάνιση του παραθύρου χρήστη για έναν πελάτη,
 * παρέχοντας δυνατότητες αναζήτησης προϊόντων, εμφάνισης του καλαθιού και της ιστορίας του,
 * και έξοδος από την εφαρμογλή.
 */
public class CustomerFrame extends JFrame {
    /**
     * Κατασκευαστής της κλάσης CustomerFrame. Δημιουργεί το παράθυρο του πελάτη με τις διάφορες δυνατότητες.
     *
     * @param frame Το κύριο παράθυρο της εφαρμογής (χρησιμοποιείται για να επιστρέψει πίσω αν αποτύχει η σύνδεση).
     * @param customer Το αντικείμενο του πελάτη που χρησιμοποιείται για την αποθήκευση και προβολή των δεδομένων του.
     */
    public CustomerFrame(Frame frame, Customer customer) {
        this.setLayout(new FlowLayout());
        this.setTitle("add");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Δημιουργία του πίνακα και του scroll pane για την εμφάνιση των προϊόντων
        JTable table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        this.setSize(500,500);
        setLayout(new BorderLayout());
        // Δημιουργία κουμπιών και πεδίων για αναζήτηση
        JButton searchbutton = new JButton("Search");
        JPanel searchpanel = new JPanel();
        String[] columnNames = {"Τίτλος", "Περιγραφή", "Κατηγορία", "Υποκατηγορία", "Τιμή"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JPanel menupanel = new JPanel();
        JTextField searchfield = new JTextField(20);
        // Δημιουργία του menu bar με τις επιλογές για το καλάθι, την ιστορία και έξοδο
        JMenuBar menuBar=new JMenuBar();
        JMenu fileMenu=new JMenu("Settings");
        JMenuItem seecart=new JMenuItem("SeeYourCart");
        JMenuItem seehistory=new JMenuItem("SeeYourHistory");
        JMenuItem logout=new JMenuItem("Logout");

        menupanel.setLayout(new BorderLayout());
        table.setEnabled(false);
        table.getTableHeader().setReorderingAllowed(false);
        //ΑctionListener για το κουμπί "SeeYourCart" (Εμφάνιση καλαθιού)
        seecart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                SeeCartFrame seeCartFrame =new SeeCartFrame(customer,CustomerFrame.this);

            }

        });
        // ActionListener για το κουμπί "SeeYourHistory" (Εμφάνιση ιστορικού αγορών)
        seehistory.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                SeeHistoryFrame seeHistoryFrame=new SeeHistoryFrame(customer,CustomerFrame.this);
            }
        });
        //ActionListener για το κουμπί αναζήτησης
        searchbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                model.setRowCount(0);
                String []items ;
                String [] item=new String[5];
                String search;
                search=Menu.SearchAsCustomer(searchfield.getText());
                if(search != null &&!search.equals("")){
                    items=search.split("@");
                    for(int i=0;i<items.length;i=i+5){
                        for(int j=0;j<5;j++){
                            if(j==4){
                                item[j]=String.format("%.2f",Double.parseDouble(items[j+i]));
                            }
                            else {
                                item[j] = items[j + i];
                            }
                        }
                        model.addRow(item);
                        table.setModel(model);
                        menupanel.add(scrollPane,BorderLayout.CENTER);
                    }

                }
                else{
                    search=Menu.EmptySearchBarAsCustomer();
                    items=search.split("@");
                    for(int i=0;i<items.length;i=i+5){
                        for(int j=0;j<5;j++){
                            if(j==4){
                                item[j]=String.format("%.2f",Double.parseDouble(items[j+i]));
                            }
                            else {
                                item[j] = items[j + i];
                            }
                        }
                        model.addRow(item);
                        table.setModel(model);
                        menupanel.add(scrollPane,BorderLayout.CENTER);
                    }
                }

                menupanel.revalidate();
                menupanel.repaint();


            }
        });
        //ActionListener για το κουμπί "Logout" (Έξοδος από το σύστημα)
        logout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //kodikas poy apothikeui ta dedomena
                customer.Quit(); // Διαγραφή της τρέχουσας συνεδρίας του πελάτη
                frame.setVisible(true);// Επιστροφή στο κύριο παράθυρο
                dispose();// Κλείσιμο του παραθύρου του πελάτη

            }
        });
        // Λειτουργικότητα όταν κλείνει το παράθυρο
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                customer.Quit();
                //kodikas poy apothikeui dedomena

            }
        });
        // Λειτουργικότητα για κλικ στον πίνακα και προσθήκη αντικειμένου στο καλάθι
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());
                if(row>=0&&col>=0){
                    AddCartDialog dialog =new AddCartDialog(frame,table.getValueAt(row,0).toString(),0,0,99999999,1,true);
                    dialog.setVisible(true);
                    if (dialog.getValue()!=0){
                        if(Menu.HaveEnough(table.getValueAt(row,0).toString(),dialog.getValue())) {
                            customer.addCart(table.getValueAt(row, 0).toString(), dialog.getValue());
                            JOptionPane.showMessageDialog(null, "Tο Αντικείμενο μπήκε επιτυχώς", "Εισαγωγή Αντικειμένου", JOptionPane.INFORMATION_MESSAGE);
                        }
                        else{
                            JOptionPane.showMessageDialog(null, "δεν υπαρχι η ποσοτιτα που ζιτας σε διαθεσιμοτιτα", "Εισαγωγή Αντικειμένου", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                }
            }
        });
        String [] item=new String[5];
        String[] items=Menu.EmptySearchBarAsCustomer().split("@");
        for(int i=0;i<items.length;i=i+5){
            for(int j=0;j<5;j++){
                if(j==4){
                    item[j]=String.format("%.2f",Double.parseDouble(items[j+i]));
                }
                else {
                    item[j] = items[j + i];
                }
            }
            model.addRow(item);
            table.setModel(model);
            menupanel.add(scrollPane,BorderLayout.CENTER);
        }
        // Προσθήκη των στοιχείων αναζήτησης και κουμπιών στο παράθυρο
        searchpanel.add(searchfield);
        searchpanel.add(searchbutton);
        add(searchpanel,BorderLayout.SOUTH);
        fileMenu.add(seecart);
        fileMenu.add(seehistory);
        fileMenu.add(logout);
        menuBar.add(fileMenu);
        add(menupanel,BorderLayout.CENTER);
        this.setJMenuBar(menuBar);
        this.setVisible(true);
    }
}
