package leetcode_review;

public class secret_word {
    public static void main(String[] args) {
        String a="block";
        String b="clock";

        char res[]=new char[a.length()];
        int freq[]=new int[26];

        for(int i=0;i<a.length();i++){
            if(a.charAt(i)==b.charAt(i)){
                res[i]='G';
            }else
            {
                res[i]='-';
                res[a.charAt(i)-'a']++;
            }
        }



        for(int i=0;i<a.length();i++)
        {
            if(res[i]=='-' && freq[a.charAt(i)-'a']>0){
                res[i]='Y';
            }

        }


        System.out.println(new String(res));

    }
}
