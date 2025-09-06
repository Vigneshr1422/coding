
import java.util.*;
public class recursion {
    public static void main(String[] args) {
    char a[]={'m','n','o','p','q'};
   
    for(int i=0;i<a.length;i++)
    {
        switch (i%2) {
            case 0:
            a[i]=a[i]+2;
                break;
            case 1:
            a[i]=a[i]+3;
            break;
            default:
            a[i]=a[i]+3;
        }
    }


    for(char k:a){
        System.out.println(k+" ");

    }

    }
}