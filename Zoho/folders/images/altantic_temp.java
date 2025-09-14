package folders.images;

public class altantic_temp {
    public static void main(String[] args) {
        int[] arr = {19, 9, 18, 7, 6, 8};
        int max = 0;
        int count = 1; // start streak with first element
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[i - 1]) {
                count++; // continue streak
            } else {
                if (count >= 3) max = Math.max(max, count);
                count = 1; // reset streak
            }
        }

        // check last streak
        if (count >= 3) max = Math.max(max, count);

        System.out.println(max);
    }
}
