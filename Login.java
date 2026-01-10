package api;
import Users.Cart;
import Users.History;
import menu.Items;
import menu.Menu;

import java.io.*;
import java.util.HashMap;
import java.util.Scanner;

public class Login {
    private HashMap<String,String> Adminfile=new HashMap<>();
    private HashMap<String, LoginCustomer> Customersfile=new HashMap<>();
    private LoginCustomer loginCustomer;
    private Scanner aScanner = new Scanner(System.in);
    private String loginname,loginpassword;
    private Boolean login=null,castorad=null;
    private boolean loginadmin=false,logincustomer=false,loginnewcustomer=false;
    private String Customerloginfirstname,Customerloginlastname;
    private Cart cart = new Cart();
    private History history = new History();

    public Login() {
        String l, name = null, password = null;
        int i = 0;
        String firstname = null, lastname = null;
        try (BufferedReader in = new BufferedReader(new FileReader("Admin.txt"))) {
            while ((l = in.readLine()) != null) {
                if (i % 2 == 0) {
                    name = l;
                } else if (i % 2 == 1) {
                    password = l;
                    Adminfile.put(name, password);
                }
                i++;

            }

        } catch (IOException e) {
            System.out.println("den brika ton admin");
        }
        i=0;
        try (BufferedReader in = new BufferedReader(new FileReader("Customer.txt"))) {
            while ((l = in.readLine()) != null) {
                if (i % 4 == 0) {
                    name = l;
                } else if (i % 4 == 1) {
                    password = l;

                } else if (i % 4 == 2) {
                    firstname = l;

                } else if (i % 4 == 3) {
                    lastname = l;
                    Customersfile.put(name, new LoginCustomer(password, firstname, lastname));

                }

                i++;

            }

        } catch (IOException e) {
            System.out.println("den brika ton admin");
        }

        /*
        while (login == null) {
            login = Login.LoginOrSingin();
        }
        if
        (login){
            while (castorad == null) {
                if (login) {
                    castorad = Login.CustomerOrAdmin();
                }
            }
            if(castorad) {
                this.Admin();
            }
            else if(!castorad) {
                this.Customer();
            }
        }
        else if (!login){
            System.out.println("dimiourgia logargiasmou os xristis");
            this.createAccount();


        }
        */

    }
    /*
public static Boolean LoginOrSingin (){
    Scanner aScanner = new Scanner(System.in);
    String line;
    System.out.println("exw logargiazmo or dimiourgia logargiazmou");
     line = aScanner.nextLine();
    if(line.equals("exw logargiazmo")){
        return true;
    }
    else if (line.equals("dimiourgia logargiazmou")){
        return false;
    }
    return null;
}

     */
        /*
    public static Boolean CustomerOrAdmin(){
        Scanner aScanner = new Scanner(System.in);
        String line;
        System.out.println("Customer or admin ");
        line = aScanner.nextLine();
        if(line.equals("admin")){
            return true;
        }
        else if (line.equals("Customer")){
            return false;
        }
        return null;
    }
         */
    public void  Admin (String name, String password) {
        //Scanner aScanner = new Scanner(System.in);
            /*System.out.println("dose onoma");
            name = aScanner.nextLine();
            System.out.println("dose password");
            password = aScanner.nextLine();*/
        for(String writename:Adminfile.keySet()) {
            if (name.equals(writename) && password.equals(Adminfile.get(writename))) {
                loginname = writename;
                loginpassword = Adminfile.get(writename);
                loginadmin = true;
                return;
            }
        }

    }
    public void Customer(String username,String password){
        String name,password1,naioroxi="oxi";
        Scanner aScanner = new Scanner(System.in);
        Cart cart2;
        Cart cart1=new Cart();


        boolean start=false;
        //System.out.println("dose onoma");
        //name = aScanner.nextLine();
        //System.out.println("dose password");
        //password1 = aScanner.nextLine();
        for(String writename:Customersfile.keySet()) {
            if(username.equals(writename)&&password.equals(Customersfile.get(writename).getPassword())) {
                try (BufferedReader in = new BufferedReader(new FileReader(username+"file.txt"))) {
                    Items ite=null;
                    String l;
                    String t, t0 = null, t1 = null, t2 = null, t3 = null;
                    double td = 0;
                    int i, ti = 0,quant;

                    int j = 0;
                    // Διαβάζουμε το αρχείο γραμμή προς γραμμή
                    while ((l = in.readLine()) != null) {
                        // Ελέγχουμε την τρέχουσα γραμμή και εκχωρούμε τις αντίστοιχες τιμές
                        if (l.equals("//newcart//")) {
                            cart2 = new Cart();
                            cart2.copy(cart1);
                            history.addHistory(cart2);
                            cart1.resetCart();

                        }
                        else if(l.equals("//start//")) {
                            start=true;
                            System.out.println("mpika");

                        }
                        else if(!start) {
                            if (j % 6 == 0) {
                                i = l.indexOf(":");
                                t0 = l.substring(i + 2); // Τίτλος προϊόντος
                            } else if (j % 6 == 1) {
                                i = l.indexOf(":");
                                t1 = l.substring(i + 2); // Περιγραφή προϊόντος
                            } else if (j % 6 == 2) {
                                i = l.indexOf(":");
                                t = l.substring(i + 2); // Τιμή προϊόντος
                                t = t.replace(",", "."); // Αντικατάσταση "," με "."
                                t = t.replace("€", ""); // Αντικατάσταση "€" με " "
                                td = Double.parseDouble(t); // Μετατροπή σε αριθμό (double)
                            } else if (j % 6 == 3) {
                                i = l.indexOf(":");
                                t2 = l.substring(i + 2); // Κατήγορια προϊόντος
                            } else if (j % 6 == 4) {
                                i = l.indexOf(":");
                                t3 = l.substring(i + 2); // Υποκατήγορια προϊόντος
                            } else if (j % 6 == 5) {
                                i = l.indexOf(":");
                                t = l.substring(i + 2); // Ποσότητα προϊόντος
                                ti = Integer.parseInt(t); // Μετατροπή σε ακέραιο (int)
                                ite = new Items(t0, t1, t2, t3, td, -1);
                                cart1.addItem(ite, ti);
                            }
                            j++;
                        }
                        else if(start){
                            if(l.contains("Κοδικως :")){
                                i=l.indexOf(":");
                                l=l.substring(i+1);
                                ite=Menu.FindItemByCode(Integer.parseInt(l));
                                System.out.println(ite);
                            }
                            else{
                                i=l.indexOf(":");
                                l=l.substring(i+2);
                                quant=Integer.parseInt(l);
                                cart.addItem(ite, quant);
                            }
                        }


                    }

                }catch(Exception e){}
                loginname=writename;
                loginpassword=Customersfile.get(writename).getPassword();
                Customerloginfirstname = Customersfile.get(writename).getFirstName();
                Customerloginlastname= Customersfile.get(writename).getLastName();
                logincustomer=true;
                return;
            }
        }
    }
    public void createAccount(String name,String password,String verifypass,String firstname,String lastname){
        String l;
        String error="";
        boolean flag1=false;
        boolean flag2=false;
        Scanner aScanner = new Scanner(System.in);
        try (BufferedReader in = new BufferedReader(new FileReader("Customer.txt"));
             BufferedWriter out =new BufferedWriter(new FileWriter("Customer.txt",true))){


                    /*System.out.println("dose onoma");
                    name = aScanner.nextLine();
                    System.out.println("dose password");
                    password = aScanner.nextLine();
                    System.out.println("epibebeose to password");
                    password1 = aScanner.nextLine();*/
            if(!password.equals(verifypass)) {
                return;

            }
            int j=0;
            while ((l = in.readLine()) != null){
                if(j%4==0){
                    if(name.equals(l)) {
                        return;
                    }
                }
                else if(j%4==1){
                    if(password.equals(l)) {
                        return;
                    }

                }
                j++;
            }

            // balto sto arxio xoris na diagracis tq palia ftistou dikotou adio arxio gia na min peta error proeretiko an kanis to caths na min peta kati
            out.write(name+"\n");
            out.write(password+"\n");
            out.write(firstname+"\n");
            out.write(lastname+"\n");
            loginname=name;
            loginpassword=password;
            Customerloginfirstname=firstname;
            Customerloginlastname=lastname;
            loginnewcustomer=true;


        } catch (Exception e) {
            System.out.println("den brika ton customer");
        }

    }
    public boolean getAdmin(){
        return loginadmin;
    }
    public boolean getCustomer(){
        return logincustomer;
    }
    public String getLoginname(){
        return loginname;
    }
    public String getLoginpassword(){
        return loginpassword;
    }
    public String getCustomerloginfirstname(){
        return Customerloginfirstname;
    }
    public String getCustomerloginlastname(){
        return Customerloginlastname;
    }
    public History getHistory(){
        return history;
    }
    public  Cart getCart(){
        return cart;
    }
    public boolean getnewCustomer(){
        return loginnewcustomer;
    }


}