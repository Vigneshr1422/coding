import java.util.*;
public class EqualStack {
    public static void main(String[] args) {
           int[] s1 = {3, 2, 1, 1, 1};
        int[] s2 = {4, 3, 2};
        int[] s3 = {1, 1, 4, 1};

        System.out.println(EqualStackFunction(s1,s2,s3));
    }

    public static int EqualStackFunction(int arr1[],int []arr2,int []arr3)
    {
        Stack<Integer> a=stackfunctionprefixsum(arr1);
        Stack<Integer> b=stackfunctionprefixsum(arr2);
        Stack<Integer> c=stackfunctionprefixsum(arr3);

        a.retainAll(b);
        a.retainAll(c);

        return a.isEmpty() ?0 :Collections.max(a);

    }

    public static Stack<Integer> stackfunctionprefixsum(int []arr)
    {
        Stack<Integer>ans=new Stack<>();
        int sum=0;
        for(int i=arr.length-1;i>=0;i--)
        {
            sum+=arr[i];
            ans.push(sum);
        }
        return ans;
    }

}
