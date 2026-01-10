package gui;

import Users.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
/**
 * Παράθυρο για την προβολή και διαχείριση του καλαθιού αγορών ενός πελάτη.
 * Επιτρέπει την προβολή, την τροποποίηση και την ολοκλήρωση μιας παραγγελίας.
 */
public class SeeCartFrame extends JFrame {
    private double price=0;
    String cart;
    private double tempprice=0;
    /**
     * Δημιουργεί το παράθυρο προβολής καλαθιού.
     *
     * @param customer Ο πελάτης του οποίου το καλάθι προβάλλεται.
     * @param parent   Το κύριο παράθυρο που άνοιξε το SeeCartFrame.
     */
    public SeeCartFrame(Customer customer,Frame parent) {


        setTitle("SeeCart");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 500);
        setLayout(new BorderLayout());
        // Δημιουργία πίνακα για την εμφάνιση των προϊόντων του καλαθιού
        JTable table = new JTable();
        JPanel menupanel = new JPanel();
        menupanel.setLayout(new BorderLayout());
        JPanel bottompanel = new JPanel();
        JScrollPane scrollPane = new JScrollPane(table);
        JLabel pricelabel = new JLabel();
        // Ορισμός των στηλών του πίνακα
        String[] columnNames = {"Τίτλος", "Περιγραφή", "Κατηγορία", "Υποκατηγορία", "Τιμή","Ποσότητα Αντικειμένων","Συνολική Αξία"};
        // Δημιουργία κουμπιών
        JButton finishorder = new JButton("Finish Your Order");
        JButton cancel = new JButton("cancel");
        /**
         * Ακύρωση της προβολής του καλαθιού και επιστροφή στο προηγούμενο παράθυρο.
         */
        cancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                parent.setVisible(true);
                dispose();
            }
        });
        /**
         * Ολοκλήρωση της παραγγελίας μετά από επιβεβαίωση του πελάτη.
         */
        finishorder.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int response = JOptionPane.showConfirmDialog(null,
                        "Το τελικό ποσό είναι "+ String.format("%.2f", price) +" θέλεις να τελειώσεις την παραγγελία σου; ", "Επιβεβαίωση",
                        JOptionPane.YES_NO_OPTION);
                if (response == JOptionPane.YES_OPTION) {
                    customer.FinishOrder();
                    parent.setVisible(true);
                    dispose();
                }

            }
        });
        // Προσθήκη ακροατή για το κλείσιμο του παραθύρου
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
        // Φόρτωση δεδομένων από το καλάθι του πελάτη
        cart=customer.seeCart();
        if(cart != null &&!cart.equals("")){
            String []items ;
            String [] item=new String[7];
            items=cart.split("@");
            for(int i=0;i<items.length;i=i+6){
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
        /**
         * Προσθήκη δυνατότητας αλλαγής ποσότητας αντικειμένων μέσω κλικ στον πίνακα.
         */
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());
                if(row>=0&&col>=0){
                    int newvalue;
                    AddCartDialog addCartDialog=new AddCartDialog(SeeCartFrame.this,"Αφαίρεση Ποσότητας",Integer.parseInt(table.getValueAt(row,5).toString()),0,Integer.parseInt(table.getValueAt(row,5).toString()),1,false);
                    addCartDialog.setVisible(true);
                    newvalue=addCartDialog.getValue();
                    customer.changeCart(table.getValueAt(row,0).toString(),newvalue);
                    model.setRowCount(0);
                    cart=customer.seeCart();
                    if(cart != null &&!cart.equals("")){
                        tempprice=0;
                        price=0;
                        String []items ;
                        String [] item=new String[7];
                        items=cart.split("@");
                        for(int i=0;i<items.length;i=i+7){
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
                            pricelabel.setText("Η συνολική αξία είναι: "+String.format("%.2f",price));
                        }

                    }

                }
            }
        });

        pricelabel.setText("Η συνολική αξία είναι: "+String.format("%.2f",price));
        bottompanel.add(pricelabel);
        bottompanel.add(finishorder);
        bottompanel.add(cancel);
        add(bottompanel, BorderLayout.SOUTH);

        add(menupanel,BorderLayout.CENTER);
        setVisible(true);
    }
}