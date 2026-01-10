package menu;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Menu {


    /**
     * HashMap που αποθηκεύει τη δημοφιλία των προϊόντων.
     * Το κλειδί είναι το όνομα του προϊόντος και η τιμή είναι ο αριθμός των πωλήσεων.
     */
    private static HashMap<String,Integer> hot =new HashMap<>();

    /**
     * HashMap που αποθηκεύει τις κατηγορίες προϊόντων και τις αντίστοιχες υποκατηγορίες τους.
     * Κάθε κατηγορία περιέχει μία λίστα με τις υποκατηγορίες του προϊόντος.
     */
    private static  HashMap<String,ArrayList<String>> category;
    /**
     * Στατικός αρχικοποιητής για την αρχικοποίηση των κατηγοριών και υποκατηγοριών προϊόντων.
     */
    static{
        // Αρχικοποιούμε το HashMap των κατηγοριών.
        category = new HashMap<>();

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Φρέσκα τρόφιμα".
         * Η κατηγορία περιλαμβάνει: "Φρούτα", "Λαχανικά", "Ψάρια", "Κρέατα".
         */
        ArrayList<String> epocategory = new ArrayList<>();
        epocategory.addAll(List.of("Φρούτα","Λαχανικά","Ψάρια","Κρέατα"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Φρέσκα τρόφιμα".
        category.put("Φρέσκα τρόφιμα",epocategory);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Κατεψυγμένα τρόφιμα".
         * Η κατηγορία περιλαμβάνει: "Κατεψυγμένα λαχανικά","Κατεψυγμένα κρέατα","Κατεψυγμένες πίτσες","Κατεψυγμένα γεύματα".
         */
        ArrayList <String> epocategory2 = new ArrayList<>();
        epocategory2.addAll(List.of("Κατεψυγμένα λαχανικά","Κατεψυγμένα κρέατα","Κατεψυγμένες πίτσες","Κατεψυγμένα γεύματα"));
        // Προσθέτουμε τις υποκατηγορίες στον HashMap για την κατηγορία "Κατεψυγμένα τρόφιμα".
        category.put("Κατεψυγμένα τρόφιμα",epocategory2);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Φρέσκα τρόφιμα".
         * Η κατηγορία περιλαμβάνει: "Φρούτα", "Λαχανικά", "Ψάρια", "Κρέατα".
         */
        ArrayList<String> epocategory3 = new ArrayList<>();
        epocategory3.addAll(List.of("Τυριά","Γιαούρτια","Γάλα","Βούτυρο"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Προϊόντα ψυγείου".
        category.put("Προϊόντα ψυγείου",epocategory3);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Αλλαντικά".
         * Η κατηγορία περιλαμβάνει: "Ζαμπόν","Σαλάμι","Μπέικον".
         */
        ArrayList<String> epocategory4 = new ArrayList<>();
        epocategory4.addAll(List.of("Ζαμπόν","Σαλάμι","Μπέικον"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Αλλαντικά".
        category.put("Αλλαντικά",epocategory4);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Αλκοολούχα ποτά".
         * Η κατηγορία περιλαμβάνει: "Μπύρα","Κρασί","Ούζο","Τσίπουρο".
         */
        ArrayList<String> epocategory5 = new ArrayList<>();
        epocategory5.addAll(List.of("Μπύρα","Κρασί","Ούζο","Τσίπουρο"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Αλκοολούχα ποτά".
        category.put("Αλκοολούχα ποτά",epocategory5);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Μη αλκοολούχα ποτά".
         * Η κατηγορία περιλαμβάνει: "Χυμοί","Αναψυκτικά","Νερό","Ενεργειακά ποτά".
         */
        ArrayList<String> epocategory6 = new ArrayList<>();
        epocategory6.addAll(List.of("Χυμοί","Αναψυκτικά","Νερό","Ενεργειακά ποτά"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Μη αλκοολούχα ποτά".
        category.put("Μη αλκοολούχα ποτά",epocategory6);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Καθαριστικά για το σπίτι".
         * Η κατηγορία περιλαμβάνει: "Καθαριστικά για το πάτωμα","Καθαριστικά για τα τζάμια","Καθαριστικά κουζίνας".
         */
        ArrayList<String> epocategory7 = new ArrayList<>();
        epocategory7.addAll(List.of("Καθαριστικά για το πάτωμα","Καθαριστικά για τα τζάμια","Καθαριστικά κουζίνας"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Καθαριστικά για το σπίτι".
        category.put("Καθαριστικά για το σπίτι",epocategory7);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Απορρυπαντικά ρούχων".
         * Η κατηγορία περιλαμβάνει: "Σκόνες πλυντηρίου","Υγρά πλυντηρίου","Μαλακτικά".
         */
        ArrayList<String> epocategory8 = new ArrayList<>();
        epocategory8.addAll(List.of("Σκόνες πλυντηρίου","Υγρά πλυντηρίου","Μαλακτικά"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Απορρυπαντικά ρούχων".
        category.put("Απορρυπαντικά ρούχων",epocategory8);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Καλλυντικά".
         * Η κατηγορία περιλαμβάνει: "Κρέμες προσώπου","Μακιγιάζ","Λοσιόν σώματος".
         */
        ArrayList<String> epocategory9 = new ArrayList<>();
        epocategory9.addAll(List.of("Κρέμες προσώπου","Μακιγιάζ","Λοσιόν σώματος"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Καλλυντικά".
        category.put("Καλλυντικά",epocategory9);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Προϊόντα στοματικής υγιεινής".
         * Η κατηγορία περιλαμβάνει: "Οδοντόκρεμες","Οδοντόβουρτσες","Στοματικά διαλύματα".
         */
        ArrayList<String> epocategory10 = new ArrayList<>();
        epocategory10.addAll(List.of("Οδοντόκρεμες","Οδοντόβουρτσες","Στοματικά διαλύματα"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Προϊόντα στοματικής υγιεινής".
        category.put("Προϊόντα στοματικής υγιεινής",epocategory10);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Πάνες".
         * Η κατηγορία περιλαμβάνει: "Πάνες για μωρά","Πάνες ενηλίκων".
         */
        ArrayList<String> epocategory11 = new ArrayList<>();
        epocategory11.addAll(List.of("Πάνες για μωρά","Πάνες ενηλίκων"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Πάνες".
        category.put("Πάνες",epocategory11);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Δημητριακά".
         * Η κατηγορία περιλαμβάνει: "Νιφάδες καλαμποκιού","Μούσλι","Βρώμη".
         */
        ArrayList<String> epocategory12 = new ArrayList<>();
        epocategory12.addAll(List.of("Νιφάδες καλαμποκιού","Μούσλι","Βρώμη"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Δημητριακά".
        category.put("Δημητριακά",epocategory12);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Ζυμαρικά".
         * Η κατηγορία περιλαμβάνει: "Μακαρόνια","Κριθαράκι","Ταλιατέλες".
         */
        ArrayList<String> epocategory13 = new ArrayList<>();
        epocategory13.addAll(List.of("Μακαρόνια","Κριθαράκι","Ταλιατέλες"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Ζυμαρικά".
        category.put("Ζυμαρικά",epocategory13);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Σνακ".
         * Η κατηγορία περιλαμβάνει: "Πατατάκια","Κράκερς","Μπάρες δημητριακών".
         */
        ArrayList<String> epocategory14 = new ArrayList<>();
        epocategory14.addAll(List.of("Πατατάκια","Κράκερς","Μπάρες δημητριακών"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Σνακ".
        category.put("Σνακ",epocategory14);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Έλαια".
         * Η κατηγορία περιλαμβάνει: "Ελαιόλαδο","Ηλιέλαιο","Σογιέλαιο".
         */
        ArrayList<String> epocategory15 = new ArrayList<>();
        epocategory15.addAll(List.of("Ελαιόλαδο","Ηλιέλαιο","Σογιέλαιο"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Έλαια".
        category.put("Έλαια",epocategory15);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Κονσέρβες".
         * Η κατηγορία περιλαμβάνει: "Κονσέρβες ψαριών","Κονσέρβες λαχανικών","Κονσέρβες φρούτων".
         */
        ArrayList<String> epocategory16 = new ArrayList<>();
        epocategory16.addAll(List.of("Κονσέρβες ψαριών","Κονσέρβες λαχανικών","Κονσέρβες φρούτων"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Κονσέρβες".
        category.put("Κονσέρβες",epocategory16);

        /**
         * Δημιουργεί και προσθέτει υποκατηγορίες για την κατηγορία "Χαρτικά".
         * Η κατηγορία περιλαμβάνει: "Χαρτί υγείας","Χαρτοπετσέτες","Χαρτομάντηλα".
         */
        ArrayList<String> epocategory17 = new ArrayList<>();
        epocategory17.addAll(List.of("Χαρτί υγείας","Χαρτοπετσέτες","Χαρτομάντηλα"));
        // Προσθέτουμε τις υποκατηγορίες στο HashMap για την κατηγορία "Χαρτικά".
        category.put("Χαρτικά",epocategory17);

    }
    /**
     * Λίστα με όλα τα προϊόντα του μενού.
     * Η λίστα αποθηκεύει τα αντικείμενα τύπου `Items`, τα οποία αντιπροσωπεύουν τα προϊόντα που φορτώνονται από το αρχείο.
     */
    private static ArrayList<Items> menuitems=new ArrayList<>();
    /**
     * Διαβάζει κάθε γραμμή του αρχείου και δημιουργεί αντικείμενα τύπου `Items` με τα δεδομένα.
     * Κάθε γραμμή στο αρχείο περιέχει τα εξής:
     * - Κατηγορία προϊόντος (π.χ. "Φρέσκα τρόφιμα", "Κατεψυγμένα τρόφιμα", κ.λπ.)
     * - Περιγραφή προϊόντος (π.χ. "Φρούτα", "Ψάρια", κ.λπ.)
     * - Τιμή προϊόντος (π.χ. 2.99 €)
     * - Τιμή ανά μονάδα (π.χ. kg ή τεμάχια)
     * Η μέθοδος αυτή αναλύει το αρχείο γραμμή-γραμμή και αποθηκεύει τα δεδομένα στα αντίστοιχα πεδία του αντικειμένου `Items`.
     *
     * @throws IOException Αν υπάρχει πρόβλημα στην ανάγνωση του αρχείου.
     */
    static {
        try (BufferedReader in = new BufferedReader(new FileReader("products.txt")))
        {
            Items ite;
            String l;
            String t,t0=null,t1=null,t2=null,t3=null;
            double td=0;
            int i,ti=0;
            int j=0;
            // Διαβάζουμε το αρχείο γραμμή προς γραμμή
            while ((l = in.readLine()) != null) {
                // Ελέγχουμε την τρέχουσα γραμμή και εκχωρούμε τις αντίστοιχες τιμές
                if(j==0)
                {
                    i=l.indexOf(":");
                    t0=l.substring(i+2); // Τίτλος προϊόντος
                    j++;
                }
                else if (j == 1) {
                    i=l.indexOf(":");
                    t1=l.substring(i+2); // Περιγραφή προϊόντος
                    j++;
                }
                else if (j == 2) {
                    i=l.indexOf(":");
                    t2=l.substring(i+2); // Κατήγορια προϊόντος
                    j++;
                }
                else if (j == 3) {
                    i=l.indexOf(":");
                    t3=l.substring(i+2); // Υποκατήγορια προϊόντος
                    j++;
                }
                else if (j == 4) {
                    i = l.indexOf(":");
                    t = l.substring(i + 2); // Τιμή προϊόντος
                    t = t.replace(",", "."); // Αντικατάσταση "," με "."
                    t = t.replace("€", ""); // Αντικατάσταση "€" με " "
                    td = Double.parseDouble(t); // Μετατροπή σε αριθμό (double)
                    j++;
                }
                else if (j == 5) {
                    i = l.indexOf(":");
                    t = l.substring(i + 2); // Ποσότητα προϊόντος
                    if (t.contains("kg")) {
                        t = t.replace("kg", "");
                    } else {
                        t = t.replace(" τεμάχια", "");
                    }
                    ti = Integer.parseInt(t); // Μετατροπή σε ακέραιο (int)
                    j++;
                    // Δημιουργούμε το αντικείμενο `Items` και το προσθέτουμε στην λίστα `menuitems`
                    ite = new Items(t0,t1,t2,t3,td,ti);
                    menuitems.add(ite);
                }
                else {

                    j = 0; // Επαναφορά της διαδικασίας για το επόμενο προϊόν
                }

            }
        }
        catch (IOException e){
            System.out.println("lathos");
        }
    }

    /**
     * Λίστες που αποθηκεύουν προϊόντα κατηγοριών.
     * Κάθε λίστα περιέχει αντικείμενα τύπου `Items` που αντιστοιχούν σε συγκεκριμένες κατηγορίες προϊόντων.
     *
     * Κάθε κατηγορία περιλαμβάνει προϊόντα που ανήκουν σε συγκεκριμένες υποκατηγορίες.
     */
    private static ArrayList<Items> freshfood=new ArrayList<>();
    private static ArrayList<Items>freezefood =new ArrayList<>();
    private static ArrayList<Items>frigeproducts=new ArrayList<>();
    private static ArrayList<Items>alantika=new ArrayList<>();
    private static ArrayList<Items>alkoholdrinks=new ArrayList<>();
    private static ArrayList<Items>nonalkoholdrinks=new ArrayList<>();
    private static ArrayList<Items>cleaners=new ArrayList<>();
    private static ArrayList<Items>clothes=new ArrayList<>();
    private static ArrayList<Items>makeup=new ArrayList<>();
    private static ArrayList<Items>mouthproducts=new ArrayList<>();
    private static ArrayList<Items>pans=new ArrayList<>();
    private static ArrayList<Items>cornflakes=new ArrayList<>();
    private static ArrayList<Items>pasta=new ArrayList<>();
    private static ArrayList<Items>snack=new ArrayList<>();
    private static ArrayList<Items>oil=new ArrayList<>();
    private static ArrayList<Items>canns=new ArrayList<>();
    private static ArrayList<Items>paper=new ArrayList<>();
    /**
     * Χάρτης (HashMap) που αντιστοιχεί την κατηγορία προϊόντων σε μια λίστα προϊόντων αυτής της κατηγορίας.
     * Κάθε κατηγορία περιέχει μια λίστα από αντικείμενα τύπου `Items`, που αντιπροσωπεύουν τα προϊόντα της αντίστοιχης κατηγορίας.
     */
    private  static HashMap<String,ArrayList<Items>> wordsCategory=new HashMap<>();
    /**
     * Μέθοδος για την κατασκευή και την κατηγοριοποίηση του μενού.
     * Αυτή η μέθοδος αναθέτει τα προϊόντα στις κατάλληλες κατηγορίες, όπως "Φρέσκα τρόφιμα", "Κατεψυγμένα τρόφιμα",
     * "Αλκοολούχα ποτά" κ.λπ., και τα αποθηκεύει σε αντίστοιχες λίστες.
     * Στη συνέχεια, αυτές οι λίστες αποθηκεύονται σε έναν χάρτη (HashMap) με το όνομα `wordsCategory`,
     * ο οποίος αντιστοιχεί το όνομα της κατηγορίας σε κάθε λίστα.
     */
    public static void constractorMenu(){
        // Επεξεργασία των προϊόντων και κατηγοριοποίηση τους
        for(Items item:menuitems){
            // Αν το προϊόν είναι φρούτα, λαχανικά, ψάρια ή κρέατα, το προσθέτουμε στα φρέσκα τρόφιμα
            if(item.getItemType().equals("Φρούτα")||item.getItemType().equals("Λαχανικά")||item.getItemType().equals("Ψάρια")||item.getItemType().equals("Κρέατα")){
                freshfood.add(item);
            }
            // Αν το προϊόν είναι κατεψυγμένα λαχανικά, κρέατα, πίτσες ή γεύματα, το προσθέτουμε στα κατεψυγμένα τρόφιμα
            else if (item.getItemType().equals("Κατεψυγμένα λαχανικά")||item.getItemType().equals("Κατεψυγμένα κρέατα")||item.getItemType().equals("Κατεψυγμένες πίτσες")||item.getItemType().equals("Κατεψυγμένα γεύματα")){
                freezefood.add(item);
            }
            // Αν το προϊόν είναι τυριά, γιαούρτια, γάλα ή βούτυρο, το προσθέτουμε στα προϊόντα ψυγείου
            else if(item.getItemType().equals("Τυριά")||item.getItemType().equals("Γιαούρτια")||item.getItemType().equals("Γάλα")||item.getItemType().equals("Βούτυρο")){
                frigeproducts.add(item);
            }
            // Αν το προϊόν είναι ζαμπόν, σαλάμι ή μπέικον, το προσθέτουμε στα αλλαντικά
            else if(item.getItemType().equals("Ζαμπόν")||item.getItemType().equals("Σαλάμι")||item.getItemType().equals("Μπέικον")){
                alantika.add(item);
            }
            // Αν το προϊόν είναι αλκοολούχα ποτά (μπύρα, κρασί, ούζο, τσίπουρο), το προσθέτουμε στα αλκοολούχα ποτά
            else if(item.getItemType().equals("Μπύρα")||item.getItemType().equals("Κρασί")||item.getItemType().equals("Ούζο")||item.getItemType().equals("Τσίπουρο")){
                alkoholdrinks.add(item);
            }
            // Αν το προϊόν είναι μη αλκοολούχο ποτό (χυμοί, αναψυκτικά, νερό, ενεργειακά ποτά), το προσθέτουμε στα μη αλκοολούχα ποτά
            else if(item.getItemType().equals("Χυμοί")||item.getItemType().equals("Αναψυκτικά")||item.getItemType().equals("Νερό")||item.getItemType().equals("Ενεργειακά ποτά")){
                nonalkoholdrinks.add(item);
            }
            // Αν το προϊόν είναι καθαριστικό για το σπίτι, το προσθέτουμε στα καθαριστικά
            else if(item.getItemType().equals("Καθαριστικά για το πάτωμα")||item.getItemType().equals("Καθαριστικά για τα τζάμια")||item.getItemType().equals("Καθαριστικά κουζίνας")){
                cleaners.add(item);
            }
            // Αν το προϊόν είναι απορρυπαντικό ρούχων, το προσθέτουμε στα απορρυπαντικά
            else if(item.getItemType().equals("Σκόνες πλυντηρίου")||item.getItemType().equals("Υγρά πλυντηρίου")||item.getItemType().equals("Μαλακτικά")){
                clothes.add(item);
            }
            // Αν το προϊόν είναι καλλυντικό (κρέμες, μακιγιάζ), το προσθέτουμε στην κατηγορία καλλυντικών
            else if(item.getItemType().equals("Κρέμες προσώπου")||item.getItemType().equals("Μακιγιάζ")||item.getItemType().equals("Λοσιόν σώματος")){
                makeup.add(item);
            }
            // Αν το προϊόν είναι στοματική υγιεινή (οδοντόκρεμες, οδοντόβουρτσες), το προσθέτουμε στην κατηγορία στοματικής υγιεινής
            else if(item.getItemType().equals("Οδοντόκρεμες")||item.getItemType().equals("Οδοντόβουρτσες")||item.getItemType().equals("Στοματικά διαλύματα")){
                mouthproducts.add(item);
            }
            // Αν το προϊόν είναι πάνες (μωρών ή ενηλίκων), το προσθέτουμε στην κατηγορία πάνες
            else if(item.getItemType().equals("Πάνες για μωρά")||item.getItemType().equals("Πάνες ενηλίκων")){
                pans.add(item);
            }
            // Αν το προϊόν είναι δημητριακά (νιφάδες καλαμποκιού, μούσλι, βρώμη), το προσθέτουμε στην κατηγορία δημητριακών
            else if(item.getItemType().equals("Νιφάδες καλαμποκιού")||item.getItemType().equals("Μούσλι")||item.getItemType().equals("Βρώμη")){
                cornflakes.add(item);
            }
            // Αν το προϊόν είναι ζυμαρικά (μακαρόνια, κριθαράκι, ταλιατέλες), το προσθέτουμε στην κατηγορία ζυμαρικών
            else if(item.getItemType().equals("Μακαρόνια")||item.getItemType().equals("Κριθαράκι")||item.getItemType().equals("Ταλιατέλες")){
                pasta.add(item);
            }
            // Αν το προϊόν είναι σνακ (πατατάκια, κράκερς, μπάρες δημητριακών), το προσθέτουμε στην κατηγορία σνακ
            else if(item.getItemType().equals("Πατατάκια")||item.getItemType().equals("Κράκερς")||item.getItemType().equals("Μπάρες δημητριακών")){
                snack.add(item);
            }
            // Αν το προϊόν είναι λάδι (ελαιόλαδο, ηλιέλαιο, σογιέλαιο), το προσθέτουμε στην κατηγορία ελαίων
            else if(item.getItemType().equals("Ελαιόλαδο")||item.getItemType().equals("Ηλιέλαιο")||item.getItemType().equals("Σογιέλαιο")){
                oil.add(item);
            }
            // Αν το προϊόν είναι κονσέρβες (ψαριών, λαχανικών, φρούτων), το προσθέτουμε στην κατηγορία κονσερβών
            else if(item.getItemType().equals("Κονσέρβες ψαριών")||item.getItemType().equals("Κονσέρβες λαχανικών")||item.getItemType().equals("Κονσέρβες φρούτων")){
                canns.add(item);
            }
            // Αν το προϊόν είναι χαρτικά (χαρτί υγείας, χαρτοπετσέτες, χαρτομάντηλα), το προσθέτουμε στην κατηγορία χαρτικών
            else if(item.getItemType().equals("Χαρτί υγείας")||item.getItemType().equals("Χαρτοπετσέτες")||item.getItemType().equals("Χαρτομάντηλα")){
                paper.add(item);
            }
        }
        // Κατηγοριοποίηση σε χάρτη με την κατηγορία ως κλειδί και τη λίστα των προϊόντων ως τιμή
        wordsCategory.put("Φρέσκα τρόφιμα",freshfood);
        wordsCategory.put("Κατεψυγμένα τρόφιμα",freezefood);
        wordsCategory.put("Προϊόντα ψυγείου",frigeproducts);
        wordsCategory.put("Αλλαντικά",alantika);
        wordsCategory.put("Αλκοολούχα ποτά",alkoholdrinks);
        wordsCategory.put("Μη αλκοολούχα ποτά",nonalkoholdrinks);
        wordsCategory.put("Καθαριστικά για το σπίτι",cleaners);
        wordsCategory.put("Απορρυπαντικά ρούχων",clothes);
        wordsCategory.put("Καλλυντικά",makeup);
        wordsCategory.put("Προϊόντα στοματικής υγιεινής",mouthproducts);
        wordsCategory.put("Πάνες",pans);
        wordsCategory.put("Δημητριακά",cornflakes);
        wordsCategory.put("Ζυμαρικά",pasta);
        wordsCategory.put("Σνακ",snack);
        wordsCategory.put("Έλαια",oil);
        wordsCategory.put("Κονσέρβες",canns);
        wordsCategory.put("Χαρτικά",paper);
        String line,name=null;
        int i=0,hotness=0;
        Items temp=null;
        try (BufferedReader in = new BufferedReader(new FileReader("hot.txt"))){
            while ((line = in.readLine()) != null) {
                if(i%2==0){
                    name=line;
                    for(Items item:menuitems){
                        if(item.getItemName().equals(line)){
                            temp=item;
                        }
                    }
                }
                else if(i%2==1){
                    hotness=Integer.parseInt(line);
                    temp.setHot(Integer.parseInt(line));
                    hot.put(name,hotness);

                }
                i++;
            }

        } catch (FileNotFoundException e) {
            System.out.println("den brethike to arxio 2");
        } catch (IOException e) {

        }

    }
    /**
     * Αυτή η μέθοδος αναζητά προϊόντα από τη λίστα `menuitems` ή τις κατηγορίες προϊόντων (`wordsCategory`)
     * με βάση το όνομα του προϊόντος που παρέχεται (itemname). Η αναζήτηση ελέγχει αν το όνομα του προϊόντος
     * περιέχει το όνομα ή τη κατηγορία του προϊόντος και επιστρέφει τα αποτελέσματα σε μορφή κειμένου
     * (συμπεριλαμβανομένων του ονόματος, περιγραφής, τιμής, κατηγορίας και τύπου του προϊόντος).
     *
     * @param itemname Το όνομα του προϊόντος για το οποίο γίνεται η αναζήτηση.
     * @return Ένα String με τα αποτελέσματα της αναζήτησης. Αν βρεθούν αποτελέσματα, επιστρέφεται μία λίστα με
     * τα προϊόντα που ταιριάζουν με το όνομα ή την κατηγορία του προϊόντος. Διαφορετικά, επιστρέφεται ένα κενό String.
     */
    public static String Search(String itemname){//Search Admin
        String s="";
        boolean flag=false;
        ArrayList<Items> listitem=new ArrayList<>();
        for(Items item:menuitems)
        {
            if (TextChanger(itemname).contains(TextChanger(item.getItemName()))) {
                s += (item.getItemName() + "@"
                        + item.getItemDescription() + "@"
                        + item.getItemCategory() + "@"
                        + item.getItemType()  + "@"
                        + item.getItemPrice() + "@"
                        +item.getItemQuantity()+"@");
                break;

            }
        }
        for(String item: wordsCategory.keySet()) {
            if (TextChanger(itemname).contains(TextChanger(item))) {
                listitem = wordsCategory.get(item);
                for (Items item1 :listitem ) {
                    if (TextChanger(itemname).contains(TextChanger(item1.getItemType()))) {
                        flag = true;
                        break;
                    }

                }

            }
        }
        if(flag) {
            for (String item : wordsCategory.keySet()) {
                if (TextChanger(itemname).contains(TextChanger(item))) {
                    listitem = wordsCategory.get(item);
                    for (Items item1 : listitem ) {
                        if (TextChanger(itemname).contains(TextChanger(item1.getItemType()))) {
                            s += (item1.getItemName() + "@"
                                    + item1.getItemDescription() + "@"
                                    + item1.getItemCategory() + "@"
                                    + item1.getItemType()  + "@"
                                    + item1.getItemPrice() + "@"
                                    +item1.getItemQuantity()+"@");
                        }
                    }

                }
            }
        }
        else {
            for (String item : wordsCategory.keySet()) {
                if (TextChanger(itemname).contains(TextChanger(item))) {
                    listitem = wordsCategory.get(item);
                    for (Items item1 : listitem) {
                        s += (item1.getItemName() + "@"
                                + item1.getItemDescription() + "@"
                                + item1.getItemCategory() + "@"
                                + item1.getItemType()  + "@"
                                + item1.getItemPrice() + "@"
                                +item1.getItemQuantity()+"@");
                    }

                }
            }
        }




        return s;
    }
    public static String SearchAsCustomer(String itemname){
        String s="";
        boolean flag=false;
        ArrayList<Items> listitem=new ArrayList<>();
        for(Items item:menuitems)
        {
            if (TextChanger(itemname).contains(TextChanger(item.getItemName()))) {
                s += (item.getItemName() + "@"
                        + item.getItemDescription() + "@"
                        + item.getItemCategory() + "@"
                        + item.getItemType()  + "@"
                        + item.getItemPrice() + "@");
                break;

            }
        }
        for(String item: wordsCategory.keySet()) {
            if (TextChanger(itemname).contains(TextChanger(item))) {
                listitem = wordsCategory.get(item);
                for (Items item1 :listitem ) {
                    if (itemname.contains(item1.getItemType())) {
                        flag = true;
                        break;
                    }

                }

            }
        }
        if(flag) {
            for (String item : wordsCategory.keySet()) {
                if (TextChanger(itemname).contains(TextChanger(item))) {
                    listitem = wordsCategory.get(item);
                    for (Items item1 : listitem ) {
                        if (itemname.contains(item1.getItemType())) {
                            s += (item1.getItemName() + "@"
                                    + item1.getItemDescription() + "@"
                                    + item1.getItemCategory() + "@"
                                    + item1.getItemType()  + "@"
                                    + item1.getItemPrice() + "@");
                        }
                    }

                }
            }
        }
        else {
            for (String item : wordsCategory.keySet()) {
                if (TextChanger(itemname).contains(TextChanger(item))) {
                    listitem = wordsCategory.get(item);
                    for (Items item1 : listitem) {
                        s += (item1.getItemName() + "@"
                                + item1.getItemDescription() + "@"
                                + item1.getItemCategory() + "@"
                                + item1.getItemType()  + "@"
                                + item1.getItemPrice() + "@");
                    }

                }
            }
        }




        return s;
    }
    /**
     * Αυτή η μέθοδος επιστρέφει το προϊόν που αντιστοιχεί στο όνομα του προϊόντος (itemname)
     * και μειώνει την ποσότητά του κατά την καθορισμένη ποσότητα (howmuch). Αν το προϊόν δεν υπάρχει ή δεν
     * υπάρχει επαρκής ποσότητα, επιστρέφει null και εκτυπώνει το κατάλληλο μήνυμα σφάλματος.
     *
     * @param itemname Το όνομα του προϊόντος που ψάχνουμε.
     * @param howmuch Η ποσότητα του προϊόντος που θέλουμε να πάρουμε.
     * @return Το αντικείμενο Items αν υπάρχει επαρκής ποσότητα, αλλιώς null.
     */
    public static Items getItem(String itemname,int howmuch){
        for(Items item:menuitems)
        {
            if (item.getItemName().equals(itemname)) {
                if (item.getItemQuantity()-howmuch >= 0) {
                    item.setItemQuantity(item.getItemQuantity()-howmuch);
                    change(item.getItemName(),item.getItemName(),item.getItemDescription(),item.getItemCategory(),item.getItemType(),item.getItemPrice(), item.getItemQuantity());

                    if (item.getItemQuantity()==0){
                        item.setIsZero(true);
                    }

                    return item;
                }
                else{
                    return null;
                }

            }
        }
        return null;
    }
    /**
     * Αυτή η μέθοδος προσθέτει ένα αντικείμενο τύπου `Items` στη λίστα `menuitems`.
     *
     * @param item Το αντικείμενο τύπου `Items` που θέλουμε να προσθέσουμε στη λίστα.
     */

    public static void addItem(Items item){
        String itemtag;
        if(item.getItemName().contains("1kg")){
            itemtag="kg";
        }
        else{
            itemtag=" τεμάχια";
        }
        try(BufferedWriter bw=new BufferedWriter(new FileWriter("products.txt",true))){
            String pricestr = String.format("%.2f",item.getItemPrice());
            pricestr = pricestr.replace('.', ',');
            bw.write("\n"+"Τίτλος: " +item.getItemName() +"\n"
                    + "Περιγραφή: "+item.getItemDescription()+"\n"
                    + "Κατηγορία: "+item.getItemCategory()+"\n"
                    + "Υποκατηγορία: "+ item.getItemType()+"\n"
                    +"Τιμή: "+ pricestr+"€"+"\n"
                    +"Ποσότητα: " +item.getItemQuantity()+itemtag+"\n");
        }catch (IOException e){
            System.out.println("den brika sto additem");
        }
        menuitems.add(item);
        for (String itemcategory : wordsCategory.keySet()) {
            if(itemcategory.equals(item.getItemCategory())){
                wordsCategory.get(itemcategory).add(item);
            }
        }
        try(BufferedWriter bw=new BufferedWriter(new FileWriter("hot.txt",true))){
            bw.write(item.getItemName()+"\n");
            bw.write("0"+"\n");
        } catch (Exception e) {
            System.out.println("den brika sto additem to arxio hot");
        }

    }
    //sto gui tha allaksei
    public static void change(String firstname,String newname,String newdec,String newcat,String newepocat,double newprice,int newquantity){
        File temp=new File("tempfile.txt");
        boolean flag=false;
        String l;
        System.out.println(firstname);
        for(Items item:menuitems){
            if(item.getItemName().equals(firstname)) {
                for(String category:wordsCategory.keySet()){
                    if(category.equals(item.getItemCategory())) {
                        wordsCategory.get(category).remove(item);
                    }
                }
                item.changeItem(newname,newdec,newcat,newepocat,newprice,newquantity);
                wordsCategory.get(newcat).add(item);
                flag=true;
            }

        }
        if(flag) {
            int i=0;
            int j=0;
            String itemtag ;
            boolean skip=false;
            try (BufferedWriter bw=new BufferedWriter( new FileWriter(temp));BufferedReader br=new BufferedReader(new FileReader("products.txt"))){
                while ((l = br.readLine()) != null) {
                    if(skip){
                        if(i<5){
                            i++;
                            continue;
                        }
                        else{
                            skip=false;
                        }

                    }
                    if(l.equals("Τίτλος: "+firstname)) {
                        if(newname.contains("1kg")){
                            itemtag="kg";
                        }
                        else {
                            itemtag = " τεμάχια";
                        }
                        i=0;
                        bw.write("Τίτλος: "+newname+"\n");
                        bw.write("Περιγραφή: "+newdec+"\n");
                        bw.write("Κατηγορία: "+newcat+"\n");
                        bw.write("Υποκατηγορία: "+newepocat+"\n");
                        String pricestr = String.format("%.2f",newprice);
                        pricestr = pricestr.replace('.', ',');
                        bw.write("Τιμή: "+pricestr+"€"+"\n");
                        bw.write("Ποσότητα: "+newquantity+""+itemtag+"\n");
                        skip=true;
                    }
                    else{

                        bw.write(l+"\n");
                    }

                }
            }catch (IOException e){
                System.out.println(e);
            }


            try {
                Files.delete(Paths.get("products.txt"));  // Διαγράφουμε το αρχικό αρχείο
                temp.renameTo(new File("products.txt"));  // Μετονομάζουμε το προσωρινό αρχείο
            } catch (IOException e) {
                System.out.println("Σφάλμα κατά τη διαγραφή ή μετονομασία του αρχείου: " + e);
            }
            i=0;
            temp=new File("tempfile.txt");
            try(BufferedWriter bw=new BufferedWriter( new FileWriter(temp));BufferedReader br=new BufferedReader(new FileReader("hot.txt"))){
                while ((l = br.readLine()) != null) {
                    if(skip){
                        if(i<1){
                            i++;
                            continue;
                        }
                    }
                    if (l.equals(firstname)) {
                        bw.write(newname+"\n");
                        bw.write("0"+"\n");
                        skip=true;
                    }
                    else{
                        bw.write(l+"\n");
                    }
                }

            } catch (Exception e) {
                System.out.println("den brika sto edititem to arxio hot");
            }
            try {
                Files.delete(Paths.get("hot.txt"));  // Διαγράφουμε το αρχικό αρχείο
                temp.renameTo(new File("hot.txt"));  // Μετονομάζουμε το προσωρινό αρχείο
            } catch (IOException e) {
                System.out.println("Σφάλμα κατά τη διαγραφή ή μετονομασία του αρχείου: " + e);
            }
        }

    }


    /**
     * Αυτή η μέθοδος αυξάνει τον βαθμό "hotness" (δηλαδή τον αριθμό δημοτικότητας) ενός προϊόντος στη λίστα "hot",
     * αν το όνομα του προϊόντος υπάρχει ήδη στην καταγραφή.
     * Εάν το προϊόν υπάρχει, ο βαθμός "hotness" του αυξάνεται κατά 1. Αν το προϊόν δεν υπάρχει στην καταγραφή,
     * η μέθοδος δεν πραγματοποιεί καμία αλλαγή.
     *
     * @param item Το αντικείμενο `Items` που θέλουμε να αυξήσουμε την "hotness".
     */
    public static void addHot(Items item){
        int temp;
        for(String name:hot.keySet()){
            if(name.equals(item.getItemName())) {
                temp=hot.get(name);
                temp++;
                item.setHot(temp);
                hot.put(name,temp);
                Menu.HottoFile();
            }
        }

    }
    /**
     * Αυτή η μέθοδος επιστρέφει τον βαθμό "hotness" (δημοτικότητα) ενός προϊόντος, αν το όνομα του προϊόντος υπάρχει
     * στην καταγραφή "hot". Αν το προϊόν δεν υπάρχει, η μέθοδος επιστρέφει -1.
     * @return Επιστρέφει τον βαθμό "hotness" του προϊόντος αν υπάρχει στην καταγραφή, διαφορετικά επιστρέφει -1.
     */
    public static String seeMostPopular(){
        String s="";
        int max=0;
        int temp;
        for(Items item:menuitems){
            System.out.println(item.getItemName()+" "+item.getHot());
            if(max<item.getHot()){
                s="";
                max=item.getHot();
                s=item.getItemName()+"@"+item.getItemDescription()+"@"+item.getItemCategory()+"@"+item.getItemType()+"@"+item.getItemPrice()+"@"+item.getItemQuantity()+"@";
            }
            else if(max==item.getHot()){
                s+=item.getItemName()+"@"+item.getItemDescription()+"@"+item.getItemCategory()+"@"+item.getItemType()+"@"+item.getItemPrice()+"@"+item.getItemQuantity()+"@";
            }

        }
        return s;
    }
    /**
     * Αυτή η μέθοδος ελέγχει αν το προϊόν με το συγκεκριμένο όνομα έχει μηδενική ποσότητα.
     * Επιστρέφει την τιμή της μεταβλητής `isZero` του προϊόντος, η οποία υποδεικνύει αν το προϊόν είναι εκτός αποθέματος.
     *
     * @return Επιστρέφει `true` αν το προϊόν έχει μηδενική ποσότητα, `false` αν έχει ποσότητα, και `null` αν το προϊόν δεν υπάρχει.
     */
    public static String OutOfStock(){
        String s="";
        for(Items item:menuitems){
            //if(item.getItemName().equals(itemname)) {
            //return item.getIsZero();
            // }
            if(item.getIsZero()){
                s+=item.getItemName()+"@"+item.getItemDescription()+"@"+item.getItemCategory()+"@"+item.getItemType()+"@"+item.getItemPrice()+"@"+item.getItemQuantity()+"@";
            }

        }
        return s;
    }
    public static String EmptySearchBar(){
        String s="";
        for(Items item:menuitems){
            s+=item.getItemName()+"@"+item.getItemDescription()+"@"+item.getItemCategory()+"@"+item.getItemType()+"@"+item.getItemPrice()+"@"+item.getItemQuantity()+"@";
        }
        return s;
    }
    public static String EmptySearchBarAsCustomer(){
        String s="";
        for(Items item:menuitems){
            s+=item.getItemName()+"@"+item.getItemDescription()+"@"+item.getItemCategory()+"@"+item.getItemType()+"@"+item.getItemPrice()+"@";
        }
        return s;
    }
    public static String TextChanger(String text){
        if (text == null) {
            return "";
        }
        text=text.replace(" ", ""); // Αφαιρεί όλα τα κενά
        // Αφαίρεση τόνων
        text = Normalizer.normalize(text, Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "");



        return text.toUpperCase();// Μετατροπή σε κεφαλαία
    }
    public static Items FindItemByCode(int code){
        for(Items item:menuitems){
            if(item.getItemcode()==code){
                return item;
            }
        }
        return null;
    }
    public static boolean HaveEnough(String  nameitem,int value){
        for(Items item:menuitems){
            if(item.getItemName().equals(nameitem)){
                if(item.getItemQuantity()-value>=0){
                    return true;
                }
            }
        }
        return false;
    }
    public static void HottoFile(){
        try (BufferedWriter bw =new BufferedWriter(new FileWriter("hot.txt"))) {
            for (String name : hot.keySet()) {
                bw.write(name+"\n");
                bw.write(hot.get(name)+"\n");
            }
        } catch (Exception e) {
            System.out.println("problima sto hot quit");
        }
    }




}
