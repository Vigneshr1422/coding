package leetcode_review;

public class isSubsequence {
    public static void main(String[] args) {
        String a="abc";
        String b="ahbgdc";

        int i=0;
        int j=0;

        while(i<a.length() && j<b.length())
        {
            if(a.charAt(i)==b.charAt(j)){
                i++;
            }
            j++;
        }

        if(i==a.length()){
            System.out.println("True");
            return;
        }

        System.out.println("false");
        
    }
    
}
