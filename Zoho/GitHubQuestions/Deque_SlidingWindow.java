package GitHubQuestions;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.*;

public class Deque_SlidingWindow {
    public static void main(String[] args) {
        int []arr={4,0,-1,3,5,3,6,8};
        ArrayList<Integer>ans=windowFunction(arr,3);
        System.out.println(ans);

    }

    public static ArrayList<Integer> windowFunction(int arr[],int k)
    {
        int n=arr.length;
        ArrayList<Integer>ans=new ArrayList<>();

        int idx=0;

        Deque<Integer>queue=new ArrayDeque<>();

        for(int i=0;i<n;i++)
        {
            if(!queue.isEmpty()&& queue.peek()==i-k){
                queue.poll();
            }

            while(!queue.isEmpty() && arr[queue.peekLast()]<arr[i]){
                queue.pollLast();
            }

            queue.offer(i);

            if(i>=k-1){
                ans.add(arr[queue.peek()]);
            }
        }

        return ans;
    }
}
