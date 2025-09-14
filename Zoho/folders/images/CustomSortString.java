package folders.images;

import java.util.*;

public class CustomSortString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String pattern = sc.next();
        String str = sc.next();

        // count frequency of str characters
        int[] freq = new int[256];
        for (char ch : str.toCharArray()) {
            freq[ch]++;
        }

        StringBuilder result = new StringBuilder();

        // follow pattern order
        for (char ch : pattern.toCharArray()) {
            while (freq[ch] > 0) {
                result.append(ch);
                freq[ch]--;
            }
        }

        // if str has chars not in pattern, add them at end
        for (char ch : str.toCharArray()) {
            while (freq[ch] > 0) {
                result.append(ch);
                freq[ch]--;
            }
        }

        System.out.println(result.toString());
    }
}
/*'
pattern: "cba"
str:     "abcdabc"
Step-by-step Execution
Count frequency of each character in str

yaml
Copy code
a: 2, b: 2, c: 2, d:1
Append characters following pattern "cba":

'c' → append 2 times → "cc"

'b' → append 2 times → "ccbb"

'a' → append 2 times → "ccbbaa"

Add remaining characters not in pattern:

'd' → append 1 time → "ccbbaad"

Output
nginx
Copy code
ccbbaad

*/