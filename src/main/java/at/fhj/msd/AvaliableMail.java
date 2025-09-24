package at.fhj.msd;

public class AvaliableMail {

    public static boolean isValid(String s){
        return s.startsWith("@")&&s.endsWith(".com");
    }
}