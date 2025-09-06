package BuildIn_String;

public class subString {
    public static void main(String[] args) {
        String a="abc";
        for(int i=0;i<a.length();i++){
                    String res="";

            for(int j=i;j<a.length();j++){
            res+=a.charAt(j);
            System.out.println(res);
        }   }
     }    
}
