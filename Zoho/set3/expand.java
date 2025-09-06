package set3;


public class expand {
    public static void main(String[] args) {

        String str="a2b3c2";
        System.out.println(function(str));
    }
    public static String function(String str){
        StringBuilder result=new StringBuilder();
        int i=0;
       while(i<str.length()){
        char ch=str.charAt(i);   
        i++;
        StringBuilder store=new StringBuilder();
        while(i<str.length() && Character.isDigit(str.charAt(i))){
            store.append(str.charAt(i));
            i++;
        }

        int count=integer_parseInt((store.toString()));
        for(int ii=0;ii<count;ii++)
        {
            result.append(ch);
        }
            
       }
        return result.toString();
    }

    public static int integer_parseInt(String x){
        int ans=0;
        int i=0;
        boolean check=false;
        if(x.charAt(i)=='-'){
            check=true;
            i++;
        }

        for(;i<x.length();i++){
            char c=x.charAt(i);
            int rem=c-'0';
            ans=ans*10+rem;
        }
        return check ? -ans :ans;
    }
}
