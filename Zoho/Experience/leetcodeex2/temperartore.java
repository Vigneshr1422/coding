package leetcodeex2;
import java.util.*;
public class temperartore {
    public static void main(String[] args) {
        int arr[]={73, 74, 75, 71, 69, 72, 76, 73};
        Stack<Integer>stack=new Stack<>();


        int ans[]=new int[arr.length];
        
        for(int i=0;i<arr.length;i++){
        while(!stack.isEmpty() && arr[i]>arr[stack.peek()])
        {
            int prev=stack.pop();
            ans[prev]=i-prev;
        }
        stack.add(i);

        }
        System.out.println(Arrays.toString(ans));

    }
}
