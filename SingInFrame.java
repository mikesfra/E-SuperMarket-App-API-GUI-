package gui;

import Users.Customer;
import api.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
/**
 * Η κλάση SignInFrame δημιουργεί ένα παράθυρο για την εγγραφή νέου χρήστη.
 */
public class SingInFrame extends JFrame {
    /**
     * Κατασκευαστής της κλάσης SignInFrame.
     *
     * @param frame Το κύριο παράθυρο της εφαρμογής, το οποίο γίνεται ξανά ορατό αν ο χρήστης κλείσει το παράθυρο.
     */
    public SingInFrame(Frame frame) {
        JButton signInButton = new JButton("Sign In");
        JLabel error = new JLabel();
        error.setForeground(Color.RED);
        // Πεδία για την εισαγωγή δεδομένων
        JTextField name = new JTextField(15);
        JPasswordField password = new JPasswordField(15);
        JPasswordField verifyPassword = new JPasswordField(15);
        JTextField firstName = new JTextField(15);
        JTextField lastName = new JTextField(15);

        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Sign In Frame");
        setSize(180, 300);
        setResizable(false);
        // Επιστροφή στο κύριο παράθυρο κατά το κλείσιμο
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.setVisible(true);
            }
        });
        //ActionListener για το κουμπί εγγραφής
        signInButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Login login = new Login();
                String pass = new String(password.getPassword());
                String verifyPass = new String(verifyPassword.getPassword());
                // Δημιουργία νέου λογαριασμού μέσω του API Login
                login.createAccount(name.getText(), pass, verifyPass, firstName.getText(), lastName.getText());
                if (login.getnewCustomer()) {
                    dispose();
                    Customer customer = new Customer(
                            login.getLoginname(),
                            login.getLoginpassword(),
                            login.getCustomerloginfirstname(),
                            login.getCustomerloginlastname(),
                            login.getCart(),
                            login.getHistory()
                    );
                    CustomerFrame customerFrame = new CustomerFrame(frame, customer);
                } else {
                    error.setText("Existing account or incorrect password confirmation.");
                }
            }
        });
        // Προσθήκη στοιχείων στο παράθυρο
        add(new JLabel("Name:"));
        add(name);
        add(new JLabel("Password:"));
        add(password);
        add(new JLabel("Verify Password:"));
        add(verifyPassword);
        add(new JLabel("First Name:"));
        add(firstName);
        add(new JLabel("Last Name:"));
        add(lastName);
        add(signInButton);
        add(error);

        setLocationRelativeTo(null); // Κεντράρισμα παραθύρου στην οθόνη
        setVisible(true);
    }
}
