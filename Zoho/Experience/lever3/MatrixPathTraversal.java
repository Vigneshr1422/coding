package lever3;

import java.util.*;

public class MatrixPathTraversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 5x5 example matrix
        int[][] mat = {
            {1,2,3,4,5},
            {6,7,8,9,0},
            {1,2,3,4,5},
            {6,7,8,9,0},
            {1,2,3,4,5}
        };

        System.out.println("Enter start row and column (1-5):");
        int row = sc.nextInt() - 1; // convert to 0-based index
        int col = sc.nextInt() - 1;
        sc.nextLine(); // consume newline

        System.out.println("Enter path (>,<,v,^):");
        String path = sc.nextLine();

        int m = mat.length;
        int n = mat[0].length;

        List<Integer> result = new ArrayList<>();
        // add starting position value
        if(row < 0 || row >= m || col < 0 || col >= n) {
            System.out.println("Invalid Start Position");
            return;
        }

        result.add(mat[row][col]);

        boolean valid = true;
        for(char move : path.toCharArray()) {
            switch(move) {
                case '>': col++; break;
                case '<': col--; break;
                case 'v': row++; break;
                case '^': row--; break;
                default: valid = false; break; // invalid character
            }
            if(row < 0 || row >= m || col < 0 || col >= n) {
                valid = false;
                break;
            }
            if(valid) result.add(mat[row][col]);
        }

        if(!valid) {
            System.out.println("Invalid Path");
        } else {
            for(int val : result) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
