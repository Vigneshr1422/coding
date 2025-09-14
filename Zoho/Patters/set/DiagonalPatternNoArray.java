package Patters.set;

public class DiagonalPatternNoArray {
    public static void main(String[] args) {
        int n = 5;

        // Total numbers to print
        int total = n * n;

        // Loop through each row
        for (int i = 1; i <= n; i++) {
            // Loop through each column
            for (int j = 1; j <= n; j++) {
                int sum = i + j - 1; // sum of row+col index along diagonal
                int start = sum * (sum - 1) / 2 + 1; // formula to get start number of this diagonal

                // Determine number for current row
                int num;
                if (sum % 2 == 0) {
                    num = start + i - 1;
                } else {
                    num = start + j - 1;
                }

                System.out.printf("%-4d", num);
            }
            System.out.println();
        }
    }
}
