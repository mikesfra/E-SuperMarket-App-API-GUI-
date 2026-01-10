package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 * Δημιουργεί την αρχική οθόνη σύνδεσης, παρέχοντας επιλογές για είσοδο ως πελάτης, διαχειριστής ή εγγραφή νέου χρήστη.
 */
public class LoginFile extends JFrame {
    /**
     * Κατασκευαστής της κλάσης LoginFile.
     * Αρχικοποιεί την οθόνη με τρία κουμπιά: "Login as Customer", "Login as Admin" και "SignIn".
     */
    public LoginFile() {
        // Δημιουργία κουμπιών
        Button  clogin = new Button("Login as Customer");
        Button  alogin = new Button("Login as Admin");
        Button singin = new Button("SingIn");
        // Ρυθμίσεις παραθύρου
        this.setTitle("Login");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        setSize(200,200);
        // Λειτουργία κουμπιού για είσοδο ως διαχειριστής
        alogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AdminLoginFrame adminLoginFrame = new AdminLoginFrame(LoginFile.this);
                setVisible(false);
            }
        });
        // Λειτουργία κουμπιού για είσοδο ως πελάτης
        clogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                CustomerLoginFrame loginFrame=new CustomerLoginFrame(LoginFile.this);
                setVisible(false);

            }
        });
        // Λειτουργία κουμπιού για εγγραφή νέου χρήστη
        singin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                SingInFrame singinFrame=new SingInFrame(LoginFile.this);
                setVisible(false);
            }
        });
        // Προσθήκη κουμπιών στο παράθυρο
        add(clogin);
        add(alogin);
        add(singin);
        // Εμφάνιση παραθύρου
        setVisible(true);
    }
}
