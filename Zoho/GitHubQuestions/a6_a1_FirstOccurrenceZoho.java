package GitHubQuestions;
public class a6_a1_FirstOccurrenceZoho {
    public static void main(String[] args) {
        String a = "zohocorporation";
        String b = "port";

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        // For each char in b, find first occurrence in a (manual search)
        for (int i = 0; i < b.length(); i++) {
            char c = b.charAt(i);
            for (int j = 0; j < a.length(); j++) {
                if (a.charAt(j) == c) {
                    if (j < min) min = j;
                    if (j > max) max = j;
                    break; // first occurrence only
                }
            }
        }

        String ans = SubString(a, min, max);
        System.out.println(ans);
    }

    public static String SubString(String str, int s, int e) {
        StringBuilder ans = new StringBuilder();
        for (int i = s; i <= e; i++) {
            ans.append(str.charAt(i));
        }
        return ans.toString();
    }
}
