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
 * Η κλάση CustomerLoginFrame δημιουργεί ένα παράθυρο σύνδεσης για τους πελάτες.
 * Παρέχει πεδία για το όνομα και τον κωδικό πρόσβασης, καθώς και λειτουργικότητα για έλεγχο της σύνδεσης.
 */
public class CustomerLoginFrame extends JFrame {

    /**
     * Κατασκευαστής της κλάσης CustomerLoginFrame.
     *
     * @param frame Το κύριο παράθυρο της εφαρμογής, το οποίο γίνεται ξανά ορατό αν ο χρήστης κλείσει το παράθυρο.
     */
    public CustomerLoginFrame(Frame frame) {
        setTitle("Login as Customer");
        // Label για εμφάνιση σφαλμάτων
        JLabel error = new JLabel();
        error.setForeground(Color.RED);

        JButton button = new JButton("Login");
        JTextField name = new JTextField(15);
        JPasswordField pwd = new JPasswordField(15);
        JCheckBox showPassword = new JCheckBox("Show Password");

        setLayout(new FlowLayout());
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Επιστροφή στο κύριο παράθυρο όταν το παράθυρο κλείνει
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                frame.setVisible(true);
            }
        });

        // Εμφάνιση ή απόκρυψη του κωδικού πρόσβασης όταν το checkbox είναι επιλεγμένο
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

        // Έλεγχος στοιχείων όταν πατιέται το κουμπί "Login"
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Login login = new Login();
                login.Customer(name.getText(), new String(pwd.getPassword())); // Μετατροπή password σε String
                if (login.getCustomer()) {
                    setVisible(false);
                    Customer customer = new Customer(
                            login.getLoginname(),
                            login.getLoginpassword(),
                            login.getCustomerloginfirstname(),
                            login.getCustomerloginlastname(),
                            login.getCart(),
                            login.getHistory()
                    );

                    // Άνοιγμα του CustomerFrame
                    CustomerFrame customerFrame = new CustomerFrame(frame, customer);
                } else {
                    error.setText("Login failed");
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

        setVisible(true);
    }
}
