package gui;

import menu.Items;
import menu.Menu;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

/**
 * Η κλάση AdminFrame είναι υπεύθυνη για την εμφάνιση και τη διαχείριση του παραθύρου του διαχειριστή.
 * Περιλαμβάνει λειτουργίες για την προσθήκη νέων προϊόντων, την αναζήτηση προϊόντων, την εμφάνιση προϊόντων εκτός αποθέματος,
 * και την εμφάνιση των πιο δημοφιλών προϊόντων.
 */

public class AdminFrame extends JFrame {
    /**
     * Κατασκευαστής της κλάσης AdminFrame. Δημιουργεί το παράθυρο του διαχειριστή με τα αντίστοιχα
     * στοιχεία και τη λειτουργικότητα.
     *
     * @param frame Το κύριο παράθυρο της εφαρμογής (που χρησιμοποιείται για το κλείσιμο).
     */
    public AdminFrame(Frame frame) {
        this.setLayout(new FlowLayout());
        this.setTitle("add");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Δημιουργία του πίνακα για την εμφάνιση των προϊόντων
        JTable table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        this.setSize(500,500);
        setLayout(new BorderLayout());
        // Δημιουργία των κουμπιών και του μενού
        JButton searchbutton = new JButton("Search");
        JPanel searchpanel = new JPanel();
        String[] columnNames = {"Τίτλος", "Περιγραφή", "Κατηγορία", "Υποκατηγορία", "Τιμή", "Ποσότητα"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JPanel menupanel = new JPanel();
        JTextField searchfield = new JTextField(20);
        JMenuBar menuBar=new JMenuBar();
        JMenu fileMenu=new JMenu("Settings");
        JMenuItem add=new JMenuItem("Add");
        JMenuItem out=new JMenuItem("SeeOutOfStock");
        JMenuItem seemp=new JMenuItem("SeeMostPopular");
        JMenuItem logout=new JMenuItem("Logout");

        menupanel.setLayout(new BorderLayout());
        table.setEnabled(false);
        table.getTableHeader().setReorderingAllowed(false);
        //ActionListener για την προσθήκη νέου προϊόντος
        add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DialogAdd dialog=new DialogAdd(AdminFrame.this);
                dialog.setVisible(true);
                if(dialog.getAddflag()) {
                    Items itemforadd = new Items(dialog.getTitle(), dialog.getDescription(), dialog.getCategory(), dialog.getEpocategorie(), dialog.getPrice(), dialog.getQuantity());
                    Menu.addItem(itemforadd); // Προσθήκη του προϊόντος στο μενού
                }
                model.setRowCount(0);
                String [] item=new String[6];
                String[] items=Menu.EmptySearchBar().split("@");
                for(int i=0;i<items.length;i=i+6){
                    for(int j=0;j<6;j++){
                        if(j==4){
                            item[j]=String.format("%.2f",Double.parseDouble(items[j+i]));
                        }
                        item[j]=items[j+i];
                    }
                    model.addRow(item);
                    table.setModel(model);
                    menupanel.add(scrollPane,BorderLayout.CENTER);
                }
                menupanel.revalidate();
                menupanel.repaint();
            }


        });
        //ActionListener για την εμφάνιση προϊόντων που είναι εκτός αποθέματος
        out.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                model.setRowCount(0);
                String []items ;
                String [] item=new String[6];
                String outofstock=Menu.OutOfStock();
                if(outofstock != null &&!outofstock.equals("")){
                    items=outofstock.split("@");
                    for(int i=0;i<items.length;i=i+6){
                        for(int j=0;j<6;j++){
                            if(j==4){
                                item[j]=String.format("%.2f",Double.parseDouble(items[j+i]));
                            }
                            item[j]=items[j+i];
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
        // Αναζήτηση προϊόντος
        searchbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                model.setRowCount(0);
                String []items ;
                String [] item=new String[6];
                String search;
                search=Menu.Search(searchfield.getText());
                if(search != null &&!search.equals("")){
                    items=search.split("@");
                    for(int i=0;i<items.length;i=i+6){
                        for(int j=0;j<6;j++){
                            if(j==4){
                                item[j]=String.format("%.2f",Double.parseDouble(items[j+i]));
                            }
                            item[j]=items[j+i];
                        }
                        model.addRow(item);
                        table.setModel(model);
                        menupanel.add(scrollPane,BorderLayout.CENTER);
                    }

                }
                else{
                    search=Menu.EmptySearchBar();
                    items=search.split("@");
                    for(int i=0;i<items.length;i=i+6){
                        for(int j=0;j<6;j++){
                            if(j==4){
                                item[j]=String.format("%.2f",Double.parseDouble(items[j+i]));
                            }
                            item[j]=items[j+i];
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
        //ActionListener για την εμφάνιση των πιο δημοφιλών προϊόντων
        seemp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                model.setRowCount(0);
                String []items ;
                String [] item=new String[6];
                String seehot=Menu.seeMostPopular();
                if(seehot != null &&!seehot.equals("")){
                    items=seehot.split("@");
                    System.out.println(seehot);
                    for(int i=0;i<items.length;i=i+6){
                        for(int j=0;j<6;j++){
                            if(j==4){
                                item[j]=String.format("%.2f",Double.parseDouble(items[j+i]));
                            }
                            item[j]=items[j+i];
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
        // Αποσύνδεση
        logout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //kodikas poy apothikeui ta dedomena
                frame.setVisible(true);
                dispose();

            }
        });
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                //kodikas poy apothikeui dedomena

            }
        });
        // Ρύθμιση του παραθύρου και των στοιχείων του
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());
                if(row>=0&&col>=0) {
                    String value = table.getValueAt(row, 0).toString();         //des mipos mporis na to alajis
                    DialogEdit dialog = new DialogEdit(AdminFrame.this, table.getValueAt(row, 0).toString(), table.getValueAt(row, 1).toString(), table.getValueAt(row, 2).toString(), table.getValueAt(row, 3).toString(), table.getValueAt(row, 4).toString(), table.getValueAt(row, 5).toString());
                    dialog.setVisible(true);
                    model.setRowCount(0);
                    String []items ;
                    String [] item=new String[6];
                    String search;
                    search=Menu.EmptySearchBar();
                    items=search.split("@");
                    for(int i=0;i<items.length;i=i+6){
                        for(int j=0;j<6;j++){
                            if(j==4){
                                item[j]=String.format("%.2f",Double.parseDouble(items[j+i]));
                            }
                            item[j]=items[j+i];
                        }
                        model.addRow(item);
                        table.setModel(model);
                        menupanel.add(scrollPane,BorderLayout.CENTER);
                    }
                    menupanel.revalidate();
                    menupanel.repaint();

                }
            }
        });
        // Αρχική εμφάνιση προϊόντων όταν το παράθυρο ανοίγει
        String [] item=new String[6];
        String[] items=Menu.EmptySearchBar().split("@");
        for(int i=0;i<items.length;i=i+6){
            for(int j=0;j<6;j++){
                item[j]=items[j+i];
            }
            model.addRow(item);
            table.setModel(model);
            menupanel.add(scrollPane,BorderLayout.CENTER);
        }
        // Προσθήκη του πάνελ αναζήτησης και των κουμπιών
        searchpanel.add(searchfield);
        searchpanel.add(searchbutton);
        add(searchpanel,BorderLayout.SOUTH);
        // Προσθήκη του μενού
        fileMenu.add(add);
        fileMenu.add(out);
        fileMenu.add(seemp);
        fileMenu.add(logout);
        menuBar.add(fileMenu);
        add(menupanel,BorderLayout.CENTER);
        this.setJMenuBar(menuBar);
        this.setVisible(true);
    }
}
