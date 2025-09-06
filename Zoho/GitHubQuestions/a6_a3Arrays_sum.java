package GitHubQuestions;

public class a6_a3Arrays_sum {
    public static void main(String[] args) {
        int [][]arr={
             
            {3,5,4,2},
            {2,4,5},
            {4,5,6,7,8},
            {4,9,2,1},
            {1,2}
        };
        
        int sum=0;
        for(int [] a:arr)
        {
            int toatl=0;
            for(int i=0;i<a.length;i++){
                toatl=toatl*10+a[i];
            }
            sum+=toatl;
        }

        System.out.println(sum);
    }
    
}
