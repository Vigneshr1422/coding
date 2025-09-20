public class fliping_digit {
 public static void main(String[] args) {
    long n=214871555;

    long ans=n^ 0XFFFF FFFF L; /* (~n) &  */
    System.out.println(ans);
 }   
}
