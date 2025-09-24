package at.fhj.msd;

public class AvaliableMail {

    public static boolean isValid(String s){
        int count = 0;
        char at= '@';

        

        if(s==null||s.startsWith("@")||!s.endsWith(".com")||s.isBlank())
            return false;

        for (int i=0;i<s.length();i++){
            if(s.charAt(i)==at)
                count++;
        }

        if(count !=1)
            return false;

        return true;

    }
}