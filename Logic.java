package api;

public class Logic {
    private static final String[] com={"search","seecart","addcart","finishorder","seehistory","test"};

    //ελεγχει αμα υπαρχουν τα commands
    public static boolean IsComExist ( String options){
        for  (int i = 0; i < com.length; i++) {
            if (com[i].equals(options))
                return true;
        }
        return false;
    }

}
