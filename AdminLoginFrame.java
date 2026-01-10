package gui;

import Users.Admin;
import api.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
/**
 * Η κλάση AdminLoginFrame είναι υπεύθυνη για την εμφάνιση του παραθύρου σύνδεσης του διαχειριστή.
 * Επιτρέπει στον χρήστη να εισάγει το όνομα χρήστη και τον κωδικό πρόσβασης, με δυνατότητα εμφάνισης ή απόκρυψης του κωδικού.
 * Επαληθεύει τα στοιχεία του χρήστη μέσω της κλάσης Login και ανοίγει το παράθυρο του διαχειριστή αν τα στοιχεία είναι σωστά.
 */
public class AdminLoginFrame extends JFrame {
    /**
     * Κατασκευαστής της κλάσης AdminLoginFrame. Δημιουργεί το παράθυρο σύνδεσης του διαχειριστή
     * και ρυθμίζει την εμφάνιση των στοιχείων για το όνομα χρήστη, τον κωδικό πρόσβασης και την αποδοχή της σύνδεσης.
     *
     * @param frame Το κύριο παράθυρο της εφαρμογής (που χρησιμοποιείται για να επιστρέψει πίσω αν αποτύχει η σύνδεση).
     */
    public AdminLoginFrame(Frame frame) {
        setTitle("Login as Admin");
        JLabel error = new JLabel();// Λεπτομέρεια σφάλματος αν αποτύχει η σύνδεση
        error.setForeground(Color.RED);// Ορίζει το χρώμα του κειμένου του σφάλματος σε κόκκινο
        JButton button = new JButton("Login");// Ορίζει το χρώμα του κειμένου του σφάλματος σε κόκκινο
        JTextField name = new JTextField(15);// Πεδίο κειμένου για το όνομα χρήστη
        JPasswordField pwd = new JPasswordField(15);// Πεδίο κωδικού πρόσβασης
        JCheckBox showPassword = new JCheckBox("Show Password");// CheckBox για την εμφάνιση του κωδικού
        // Ρυθμίσεις layout και μεγέθους του παραθύρου
        setLayout(new FlowLayout());
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Εμφάνιση του παραθύρου στο κέντρο της οθόνης
        // Επεξεργασία του παραθύρου όταν κλείνει
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                frame.setVisible(true);
            }
        });

        // Λειτουργικότητα στο checkbox για εμφάνιση/απόκρυψη password
        showPassword.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPassword.isSelected()) {
                    pwd.setEchoChar((char) 0); // Εμφάνιση password
                } else {
                    pwd.setEchoChar('*'); // Απόκρυψη password
                }
            }
        });

        // Λειτουργικότητα κουμπιού login
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Login login = new Login();// Δημιουργία ενός αντικειμένου Login για έλεγχο σύνδεσης
                login.Admin(name.getText(), new String(pwd.getPassword())); // Μετατροπή password σε String
                if (login.getAdmin()) {// Αν τα στοιχεία είναι σωστά
                    setVisible(false);// Κλείσιμο του παραθύρου σύνδεσης
                    AdminFrame adminFrame = new AdminFrame(frame);// Άνοιγμα του παραθύρου του διαχειριστή
                } else {
                    error.setText("Login failed");// Εμφάνιση μηνύματος σφάλματος αν η σύνδεση αποτύχει
                }
            }
        });

        // Προσθήκη στοιχείων στο παράθυρο
        add(new JLabel("Name:"));
        add(name);
        add(new JLabel("Password:"));
        add(pwd);
        add(showPassword);
        add(button);
        add(error);

        setVisible(true);//Εμφάνιση του frame
    }
}
