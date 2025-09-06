
public class wordsearch {
    public static void main(String[] args) {
        String str = "welcometozoho ";
        int size = 5;
        char[][] arr = new char[size][size];
        int index = 0;

        // Fill the matrix
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (index < str.length()) {
                    arr[i][j] = str.charAt(index++);
                } else {
                    arr[i][j] = '*';
                }
            }
        }

        // Print matrix
        for (char[] a : arr) {
            for (char x : a) {
                System.out.print(x + " ");
            }
            System.out.println();
        }

        String tar = "oho";
        boolean found = false;

        // Horizontal search
        for (int i = 0; i < size && !found; i++) {
            for (int j = 0; j <= size - tar.length(); j++) {
                boolean match = true;
                for (int k = 0; k < tar.length(); k++) {
                    if (arr[i][j + k] != tar.charAt(k)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    System.out.println("Start index: " + i + "," + j);
                    System.out.println("End index: " + i + "," + (j + tar.length() - 1));
                    found = true;
                    break;
                }
            }
        }

        // Vertical search
        for (int i = 0; i <= size - tar.length() && !found; i++) {
            for (int j = 0; j < size; j++) {
                boolean match = true;
                for (int k = 0; k < tar.length(); k++) {
                    if (arr[i + k][j] != tar.charAt(k)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    System.out.println("Start index: " + i + "," + j);
                    System.out.println("End index: " + (i + tar.length() - 1) + "," + j);
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Not found");
        }
    }
}
